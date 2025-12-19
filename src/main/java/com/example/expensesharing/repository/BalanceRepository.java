package com.example.expensesharing.repository;

import com.example.expensesharing.entity.Balance;
import com.example.expensesharing.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BalanceRepository extends JpaRepository<Balance, Long> {

    Optional<Balance> findByFromUserAndToUser(User fromUser, User toUser);

    List<Balance> findByFromUser_IdOrToUser_Id(Long fromUserId, Long toUserId);
}
