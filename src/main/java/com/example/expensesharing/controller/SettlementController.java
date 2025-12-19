package com.example.expensesharing.controller;

import com.example.expensesharing.entity.Balance;
import com.example.expensesharing.entity.User;
import com.example.expensesharing.repository.BalanceRepository;
import com.example.expensesharing.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/settle")
public class SettlementController {

    private final BalanceRepository balanceRepository;
    private final UserRepository userRepository;

    public SettlementController(BalanceRepository balanceRepository,
                                UserRepository userRepository) {
        this.balanceRepository = balanceRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public String settle(
            @RequestParam Long fromUserId,
            @RequestParam Long toUserId,
            @RequestParam Double amount) {

        User fromUser = userRepository.findById(fromUserId)
                .orElseThrow(() -> new RuntimeException("From user not found"));

        User toUser = userRepository.findById(toUserId)
                .orElseThrow(() -> new RuntimeException("To user not found"));

        Balance balance = balanceRepository
                .findByFromUserAndToUser(fromUser, toUser)
                .orElseThrow(() -> new RuntimeException("No dues found"));

        if (amount >= balance.getAmount()) {
            balanceRepository.delete(balance);
        } else {
            balance.setAmount(balance.getAmount() - amount);
            balanceRepository.save(balance);
        }

        return "Settlement successful";
    }
}
