package com.wallet.p2p_wallet.controller;

import com.wallet.p2p_wallet.model.User;
import com.wallet.p2p_wallet.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

	private static final Logger logger = LoggerFactory.getLogger(UserController.class);

	@Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
    	logger.info("register controller : " + user);
        try {
            User newUser = userService.registerUser(user);
            return ResponseEntity.ok("User registered successfully: " + newUser.getUsername());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
    	logger.info("login controller : " + user);
        try {
            boolean isAuthenticated = userService.authenticate(user.getUsername(), user.getPassword());
            if (isAuthenticated) {
                return ResponseEntity.ok("Login successful for user: " + user.getUsername());
            } else {
                return ResponseEntity.status(401).body("Invalid username or password");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
        }
    }
}
