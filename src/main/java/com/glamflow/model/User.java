package com.glamflow.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String name;
    @Column(nullable = false, unique = true) private String email;
    @Column(name = "password_hash", nullable = false) private String passwordHash;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private Role role;
    private String phone;
    private String specialty;
    @Column(name = "created_at") private LocalDateTime createdAt;
    @Column(nullable = false) private boolean active = true;

    public enum Role { OWNER, MANAGER, RECEPTIONIST, STYLIST }

    public User() {}
    public User(Long id, String name, String email, String passwordHash, Role role, String phone, String specialty, boolean active) {
        this.id=id; this.name=name; this.email=email; this.passwordHash=passwordHash; this.role=role; this.phone=phone; this.specialty=specialty; this.active=active;
    }

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public static UserBuilder builder() { return new UserBuilder(); }
    public static class UserBuilder {
        private Long id; private String name, email, passwordHash, phone, specialty;
        private Role role; private boolean active = true;
        public UserBuilder id(Long v) { this.id=v; return this; }
        public UserBuilder name(String v) { this.name=v; return this; }
        public UserBuilder email(String v) { this.email=v; return this; }
        public UserBuilder passwordHash(String v) { this.passwordHash=v; return this; }
        public UserBuilder role(Role v) { this.role=v; return this; }
        public UserBuilder phone(String v) { this.phone=v; return this; }
        public UserBuilder specialty(String v) { this.specialty=v; return this; }
        public UserBuilder active(boolean v) { this.active=v; return this; }
        public User build() { return new User(id, name, email, passwordHash, role, phone, specialty, active); }
    }
}
