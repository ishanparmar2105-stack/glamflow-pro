package com.glamflow.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    private String email;
    @Column(nullable = false) private String phone;
    private LocalDate dob;
    private LocalDate anniversary;
    @Column(name = "loyalty_points") private int loyaltyPoints = 0;
    @Column(nullable = false) private String tier = "BRONZE";
    @Column(columnDefinition = "TEXT") private String notes;
    @Column(name = "created_at") private LocalDateTime createdAt;

    public Customer() {}
    public Customer(Long id, String name, String email, String phone, int loyaltyPoints, String tier, String notes) {
        this.id=id; this.name=name; this.email=email; this.phone=phone; this.loyaltyPoints=loyaltyPoints; this.tier=tier; this.notes=notes;
    }
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; } public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getDob() { return dob; } public void setDob(LocalDate dob) { this.dob = dob; }
    public LocalDate getAnniversary() { return anniversary; }
    public int getLoyaltyPoints() { return loyaltyPoints; } public void setLoyaltyPoints(int v) { this.loyaltyPoints = v; }
    public String getTier() { return tier; } public void setTier(String tier) { this.tier = tier; }
    public String getNotes() { return notes; } public void setNotes(String notes) { this.notes = notes; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public static CBuilder builder() { return new CBuilder(); }
    public static class CBuilder {
        private Long id; private String name, email, phone, tier = "BRONZE", notes; private int loyaltyPoints;
        public CBuilder id(Long v) { id=v; return this; }
        public CBuilder name(String v) { name=v; return this; }
        public CBuilder email(String v) { email=v; return this; }
        public CBuilder phone(String v) { phone=v; return this; }
        public CBuilder loyaltyPoints(int v) { loyaltyPoints=v; return this; }
        public CBuilder tier(String v) { tier=v; return this; }
        public CBuilder notes(String v) { notes=v; return this; }
        public Customer build() { return new Customer(id, name, email, phone, loyaltyPoints, tier, notes); }
    }
}
