package com.wallet.p2p_wallet.service;

import com.wallet.p2p_wallet.model.Transaction;
import com.wallet.p2p_wallet.model.Wallet;
import com.wallet.p2p_wallet.repository.TransactionRepository;
import com.wallet.p2p_wallet.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public BigDecimal getBalance(String username) {
        Wallet wallet = walletRepository.findByUser_Username(username)
                .orElseThrow(() -> new RuntimeException("Wallet not found for user: " + username));
        return wallet.getBalance();
    }

    public String transfer(String fromUsername, String toUsername, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Transfer amount must be greater than zero.");
        }

        Wallet senderWallet = walletRepository.findByUser_Username(fromUsername)
                .orElseThrow(() -> new RuntimeException("Sender wallet not found"));
        Wallet receiverWallet = walletRepository.findByUser_Username(toUsername)
                .orElseThrow(() -> new RuntimeException("Receiver wallet not found"));

        if (senderWallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        senderWallet.setBalance(senderWallet.getBalance().subtract(amount));
        receiverWallet.setBalance(receiverWallet.getBalance().add(amount));

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        Transaction transaction = new Transaction(fromUsername, toUsername, amount);
        transactionRepository.save(transaction);

        return "Transfer successful!";
    }
}
