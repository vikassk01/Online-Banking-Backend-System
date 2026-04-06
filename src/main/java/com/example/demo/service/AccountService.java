package com.example.demo.service;

import com.example.demo.model.Account;
import com.example.demo.model.Transaction;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    public Account createAccount(Account acc) {
        acc.setBalance(0);
        return accountRepo.save(acc);
    }

    public Account deposit(Long accountId, double amount) {
        Account acc = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        accountRepo.save(acc);

        Transaction t = new Transaction();
        t.setAccountId(accountId); 
        t.setType("DEPOSIT");
        t.setAmount(amount);
        t.setTime(LocalDateTime.now());

        transactionRepo.save(t);
        return acc;
    }

    public Account withdraw(Long accountId, double amount) {
        Account acc = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        accountRepo.save(acc);

        Transaction t = new Transaction();
        t.setAccountId(accountId);
        t.setType("WITHDRAW");
        t.setAmount(amount);
        t.setTime(LocalDateTime.now());

        transactionRepo.save(t);
        return acc;
    }

    public double getBalance(Long accountId) {
        return accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"))
                .getBalance();
    }

    public List<Transaction> getTransactions(Long accountId) {
        return transactionRepo.findAll()
                .stream()
                .filter(t -> t.getAccountId().equals(accountId)) 
                .toList();
    }
}