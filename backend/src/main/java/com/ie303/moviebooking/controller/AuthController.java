package com.ie303.moviebooking.controller;

import com.ie303.moviebooking.dto.AuthRequest;
import com.ie303.moviebooking.model.User;
import com.ie303.moviebooking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;

    // Endpoint 1: Sign Up
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest request) {
        // Check if user already exists
        if (userRepository.findByUsername(request.getUsername()) != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username already exists!");
        }

        // Create new user (Storing plain text password for 5-hour MVP speed)
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(request.getPassword()); 
        newUser.setRole("USER");
        
        userRepository.save(newUser);
        
        return ResponseEntity.ok(newUser);
    }

    // Endpoint 2: Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername());
        
        // Validate user exists and password matches
        if (user == null || !user.getPassword().equals(request.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password!");
        }

        // Success! Return the user data (Frontend will save this in localStorage)
        return ResponseEntity.ok(user);
    }
}