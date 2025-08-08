package com.wallet.p2p_wallet.repository;

import com.wallet.p2p_wallet.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByUsername(String username);  // Custom finder by username
}
