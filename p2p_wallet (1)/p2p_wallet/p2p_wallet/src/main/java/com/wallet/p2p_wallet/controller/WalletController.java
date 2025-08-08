package com.wallet.p2p_wallet.controller;

import com.wallet.p2p_wallet.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/wallet")
@CrossOrigin(origins = "*") // Allow CORS for frontend requests
public class WalletController {

    @Autowired
    private WalletService walletService;

    // Get wallet balance for a given username
    @GetMapping("/{username}/balance")
    public ResponseEntity<?> getBalance(@PathVariable String username) {
        try {
            BigDecimal balance = walletService.getBalance(username);
            return ResponseEntity.ok(Map.of("balance", balance));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Transfer money between users
    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody Map<String, Object> payload) {
        try {
            String fromUserId = (String) payload.get("fromUserId");
            String toUserId = (String) payload.get("toUserId");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());

            String message = walletService.transfer(fromUserId, toUserId, amount);
            return ResponseEntity.ok(Map.of("message", message));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
