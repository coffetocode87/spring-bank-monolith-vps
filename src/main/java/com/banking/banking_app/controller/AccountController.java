package com.banking.banking_app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.banking.banking_app.model.Account;
import com.banking.banking_app.model.Transaction;
import com.banking.banking_app.service.AccountService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private  AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

       @GetMapping("/me")
    public ResponseEntity<Account> getMyAccount(@AuthenticationPrincipal UserDetails userDetails) {
        Account account = accountService.getAccountByUsername(userDetails.getUsername());
        return ResponseEntity.ok(account);
    }

    // ✅ Transfer uang antar akun
    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transfer(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String toAccountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam(required = false) String description) {

        Transaction tx = accountService.transfer(userDetails.getUsername(), toAccountNumber, amount, description);
        return ResponseEntity.ok(tx);
    }

    // ✅ Lihat riwayat transaksi akun user
    @GetMapping("/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@AuthenticationPrincipal UserDetails userDetails) {
        List<Transaction> transactions = accountService.getTransactions(userDetails.getUsername());
        return ResponseEntity.ok(transactions);
    }
}
