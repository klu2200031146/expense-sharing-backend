package com.example.expensesharing.service;

import com.example.expensesharing.entity.*;
import com.example.expensesharing.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepo;
    private final BalanceRepository balanceRepo;
    private final UserRepository userRepo;

    public ExpenseService(ExpenseRepository expenseRepo,
                          BalanceRepository balanceRepo,
                          UserRepository userRepo) {
        this.expenseRepo = expenseRepo;
        this.balanceRepo = balanceRepo;
        this.userRepo = userRepo;
    }

    public void addExpense(Long paidById, Double amount, List<Long> userIds) {

        User paidBy = userRepo.findById(paidById)
                .orElseThrow(() -> new RuntimeException("Paid user not found"));

        double splitAmount = amount / userIds.size();

        for (Long userId : userIds) {

            if (userId.equals(paidById)) continue;

            User user = userRepo.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            updateBalance(user, paidBy, splitAmount);
        }
    }

    private void updateBalance(User from, User to, Double amount) {

        Balance balance = balanceRepo
                .findByFromUserAndToUser(from, to)
                .orElseGet(() -> {
                    Balance b = new Balance();
                    b.setFromUser(from);
                    b.setToUser(to);
                    b.setAmount(0.0);
                    return b;
                });

        balance.setAmount(balance.getAmount() + amount);
        balanceRepo.save(balance);
    }
}
