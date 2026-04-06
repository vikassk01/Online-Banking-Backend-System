package com.example.demo.controller;

import com.example.demo.model.Account;
import com.example.demo.model.Transaction;
import com.example.demo.service.AccountService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account create(@RequestBody Account acc) {
        return service.createAccount(acc);
    }

    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable("id") Long id,
                           @RequestParam("amount") double amount) {
        return service.deposit(id, amount);
    }

    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable("id") Long id,
                            @RequestParam("amount") double amount) {
        return service.withdraw(id, amount);
    }

    @GetMapping("/{id}/balance")
    public double getBalance(@PathVariable("id") Long id) {
        return service.getBalance(id);
    }

    @GetMapping("/{id}/transactions")
    public List<Transaction> getTransactions(@PathVariable("id") Long id) {
        return service.getTransactions(id);
    }
}