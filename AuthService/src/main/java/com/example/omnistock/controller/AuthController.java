package com.example.omnistock.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.omnistock.dto.LoginRequest;
import com.example.omnistock.dto.RegisterRequest;
import com.example.omnistock.model.User;
import com.example.omnistock.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    // =========================
    // REGISTER
    // =========================
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request) {

        try {
            User user = service.register(request);

            Map<String, Object> response = new HashMap<>();

            response.put("message", "Registration successful");
            response.put("id", user.getId());

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(
                        Map.of(
                            "message",
                            e.getMessage()
                        )
                    );
        }
    }

    // =========================
    // LOGIN
    // =========================
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        try {
            String token = service.login(request);

            User user =
                    service.getUser(request.getEmail());

            Map<String, Object> userData =
                    new HashMap<>();

            userData.put("id", user.getId());
            userData.put("name", user.getName());
            userData.put("email", user.getEmail());
            userData.put("role", user.getRole());
            userData.put("status", user.getStatus());

            Map<String, Object> response =
                    new HashMap<>();

            response.put("token", token);
            response.put("user", userData);

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity
                    .status(401)
                    .body(
                        Map.of(
                            "message",
                            "Invalid email or password"
                        )
                    );
        }
    }

    // =========================
    // GET ALL USERS
    // =========================
    @GetMapping("/users")
    public ResponseEntity<List<Map<String, Object>>>
            getAllUsers() {

        List<User> users =
                service.getAllUsers();

        List<Map<String, Object>> response =
                users.stream()
                     .map(user -> {

                         Map<String, Object> userData =
                                 new HashMap<>();

                         userData.put(
                                 "id",
                                 user.getId()
                         );

                         userData.put(
                                 "name",
                                 user.getName()
                         );

                         userData.put(
                                 "email",
                                 user.getEmail()
                         );

                         userData.put(
                                 "role",
                                 user.getRole()
                         );

                         userData.put(
                                 "status",
                                 user.getStatus()
                         );

                         // Password intentionally not returned

                         return userData;

                     })
                     .toList();

        return ResponseEntity.ok(response);
    }

    // =========================
    // RESET PASSWORD
    // =========================
    @PutMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestParam String email,
            @RequestParam String newPassword) {

        try {

            service.resetPassword(
                    email,
                    newPassword
            );

            return ResponseEntity.ok(
                    Map.of(
                        "message",
                        "Password reset successful"
                    )
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(
                        Map.of(
                            "message",
                            e.getMessage()
                        )
                    );
        }
    }
}