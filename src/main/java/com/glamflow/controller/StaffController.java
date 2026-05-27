package com.glamflow.controller;

import com.glamflow.model.User;
import com.glamflow.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/staff")
public class StaffController {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public StaffController(UserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo; this.encoder = encoder;
    }

    @GetMapping
    public List<User> list(@RequestParam(required = false) String role) {
        if (role != null) return userRepo.findByRole(User.Role.valueOf(role));
        return userRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, String> body) {
        var user = User.builder().name(body.get("name")).email(body.get("email")).phone(body.get("phone"))
                .role(User.Role.valueOf(body.getOrDefault("role", "STYLIST")))
                .specialty(body.get("specialty"))
                .passwordHash(encoder.encode(body.getOrDefault("password", "staff123"))).active(true).build();
        return ResponseEntity.ok(userRepo.save(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return userRepo.findById(id).map(u -> {
            if (body.containsKey("name")) u.setName(body.get("name"));
            if (body.containsKey("email")) u.setEmail(body.get("email"));
            if (body.containsKey("phone")) u.setPhone(body.get("phone"));
            if (body.containsKey("role")) u.setRole(User.Role.valueOf(body.get("role")));
            if (body.containsKey("specialty")) u.setSpecialty(body.get("specialty"));
            if (body.containsKey("active")) u.setActive(Boolean.parseBoolean(body.get("active")));
            return ResponseEntity.ok(userRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }
}
