package com.bank.model;

import java.util.ArrayList;

import jakarta.persistence.*;

@Entity
@Table(name = "account")
public class Account {
    @Id
    @Column(name = "account_number")
    private int accountNumber;
    @Column(name = "account_holder_name")
    private String accountHolderName;
    @Column(name = "balance")
    private double balance;
    @Transient
    private ArrayList<String> transactionHistory = new ArrayList<>();

    public Account() {

    }

    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;

    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid Balance");
        }
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + "\nAccount HolderName: " + accountHolderName
                + "\nBalance: " + balance;

    }

    public void addTransactions(String transaction) {
        transactionHistory.add(transaction);
    }

    public void displayTransaction() {
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }

}
