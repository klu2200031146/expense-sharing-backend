package com.example.expensesharing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.expensesharing.repository.BalanceRepository;
import com.example.expensesharing.entity.Balance;

import java.util.List;
@RestController
@RequestMapping("/balances")
public class BalanceController {

    @Autowired
    private BalanceRepository balanceRepository;

    @GetMapping("/user/{userId}")
    public List<Balance> getBalancesForUser(@PathVariable Long userId) {
        return balanceRepository.findByFromUser_IdOrToUser_Id(userId, userId);
    }
}
