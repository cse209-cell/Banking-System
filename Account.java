package model;

import java.lang.classfile.CustomAttribute;

public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected String branch;
    protected CustomAttribute holder;

    public Account(String accountNumber, double balance, String branch, CustomAttribute holder) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.holder = holder;
    }

    public Account(CustomAttribute holder) {
        this.holder = holder;
    }

    // Basic business logic: Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Basic business logic: Withdraw (can be overridden by child classes)
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Abstract method for polymorphism (calculated differently per account type)[cite: 3]
    public abstract void calculateMonthlyInterest();

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getBranch() {
        return branch;
    }

    public CustomAttribute getHolder() {
        return holder;
    }

    public void setHolder(CustomAttribute holder) {
        this.holder = holder;
    }
}