package com.wallet.p2p_wallet.controller;

import com.wallet.p2p_wallet.model.Transaction;
import com.wallet.p2p_wallet.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody Transaction transaction) {
        try {
            Transaction saved = transactionService.makeTransfer(transaction);
            return ResponseEntity.ok("Transfer successful. ID: " + saved.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Transfer failed: " + e.getMessage());
        }
    }

    @GetMapping("/transactions/{username}")
    public ResponseEntity<?> getTransactions(@PathVariable String username) {
        try {
            List<Transaction> list = transactionService.getTransactionsByUsername(username);
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching transactions: " + e.getMessage());
        }
    }
}
