package com.example.expensesharing.service;

import com.example.expensesharing.entity.Balance;
import com.example.expensesharing.entity.User;
import com.example.expensesharing.repository.BalanceRepository;
import com.example.expensesharing.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class SettlementService {

    @Autowired
    private BalanceRepository balanceRepository;

    @Autowired
    private UserRepository userRepository;

    public void settle(Long fromUserId, Long toUserId, Double amount) {

        User fromUser = userRepository.findById(fromUserId)
                .orElseThrow(() -> new RuntimeException("From User not found"));

        User toUser = userRepository.findById(toUserId)
                .orElseThrow(() -> new RuntimeException("To User not found"));

        Balance balance = balanceRepository
                .findByFromUserAndToUser(fromUser, toUser)
                .orElse(new Balance());

        balance.setFromUser(fromUser);
        balance.setToUser(toUser);
        balance.setAmount(
                balance.getAmount() == null
                        ? -amount
                        : balance.getAmount() - amount
        );

        balanceRepository.save(balance);
    }
}
