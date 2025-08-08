package com.wallet.p2p_wallet.service;

import com.wallet.p2p_wallet.controller.UserController;
import com.wallet.p2p_wallet.model.User;
import com.wallet.p2p_wallet.model.Wallet;
import com.wallet.p2p_wallet.repository.UserRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class UserService {
	
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {
        if (userRepository.existsById(user.getUsername())) {
            throw new RuntimeException("User already exists");
        }

        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Create and link wallet
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.ZERO);

        user.setWallet(wallet);
        wallet.setUser(user);

        // Save user — wallet saved automatically due to cascade
        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findById(username);
    }

    public boolean authenticate(String username, String rawPassword) {
    	logger.info("login service : " + username + " " + rawPassword);
        Optional<User> optionalUser = userRepository.findById(username);
    	logger.info("after user login repository : " + optionalUser);

        if (optionalUser.isEmpty()) {
            return false;
        }
        User user = optionalUser.get();
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }
}
