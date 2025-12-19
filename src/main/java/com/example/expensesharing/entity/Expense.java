package com.example.expensesharing.entity;

import com.example.expensesharing.enums.SplitType;
import jakarta.persistence.*;

@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private double amount;

    @ManyToOne
    private User paidBy;

    @ManyToOne
    private Group group;

    @Enumerated(EnumType.STRING)
    private SplitType splitType;

    public Expense() {
    }

    public Expense(Long id, String description, double amount,
                   User paidBy, Group group, SplitType splitType) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.paidBy = paidBy;
        this.group = group;
        this.splitType = splitType;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public Group getGroup() {
        return group;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaidBy(User paidBy) {
        this.paidBy = paidBy;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setSplitType(SplitType splitType) {
        this.splitType = splitType;
    }
}
