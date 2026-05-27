package com.glamflow.controller;

import com.glamflow.model.User;
import com.glamflow.repository.UserRepository;
import com.glamflow.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepo, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo; this.encoder = encoder; this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        return userRepo.findByEmail(email)
                .filter(u -> encoder.matches(password, u.getPasswordHash()))
                .map(u -> {
                    String token = jwtUtil.generateToken(u.getEmail(), u.getRole().name());
                    return ResponseEntity.ok(Map.of(
                            "token", token,
                            "user", Map.of("id", u.getId(), "name", u.getName(), "email", u.getEmail(), "role", u.getRole().name())
                    ));
                })
                .orElse(ResponseEntity.status(401).body(Map.of("message", "Invalid email or password")));
    }
}
