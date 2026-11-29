package com.example.omnistock.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.omnistock.dto.LoginRequest;
import com.example.omnistock.dto.RegisterRequest;
import com.example.omnistock.model.User;
import com.example.omnistock.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // =========================
    // REGISTER USER
    // =========================
    public User register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // Encrypt password using BCrypt
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(request.getRole());
        user.setStatus("Active");

        return userRepository.save(user);
    }

    // =========================
    // LOGIN USER
    // =========================
    public String login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatches) {
            throw new RuntimeException("Invalid password");
        }

        if (user.getStatus() != null
                && !user.getStatus().equalsIgnoreCase("Active")) {

            throw new RuntimeException("Account is inactive");
        }

        // Generate JWT
        return jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );
    }

    // =========================
    // GET USER BY EMAIL
    // =========================
    public User getUser(String email) {

        return userRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );
    }

    // =========================
    // GET ALL USERS
    // =========================
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    // =========================
    // RESET PASSWORD
    // =========================
    public void resetPassword(
            String email,
            String newPassword) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );

        // Convert new password into BCrypt hash
        String encodedPassword =
                passwordEncoder.encode(newPassword);

        user.setPassword(encodedPassword);

        userRepository.save(user);
    }
}