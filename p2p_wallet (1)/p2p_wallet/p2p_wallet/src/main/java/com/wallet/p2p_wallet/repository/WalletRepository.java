package com.wallet.p2p_wallet.repository;

import com.wallet.p2p_wallet.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser_Username(String username);
}
