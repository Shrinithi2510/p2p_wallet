package com.wallet.p2p_wallet.service;

import com.wallet.p2p_wallet.model.Transaction;
import com.wallet.p2p_wallet.repository.TransactionRepository;
import com.wallet.p2p_wallet.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private WalletService walletService;

    public Transaction makeTransfer(Transaction transaction) {
        String sender = transaction.getSender();
        String receiver = transaction.getReceiver();
        BigDecimal amount = transaction.getAmount();

        // Trigger wallet update
        walletService.transfer(sender, receiver, amount);

        // Set timestamp and save transaction
        transaction.setTimestamp(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionsByUsername(String username) {
        return transactionRepository.findBySenderOrReceiverOrderByTimestampDesc(username, username);
    }
}
