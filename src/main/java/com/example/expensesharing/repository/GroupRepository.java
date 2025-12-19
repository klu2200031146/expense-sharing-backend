package com.example.expensesharing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.expensesharing.entity.Group;

public interface GroupRepository extends JpaRepository<Group, Long> {
}
