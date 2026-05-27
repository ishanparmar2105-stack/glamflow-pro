package com.glamflow.model;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class SalonService {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String category;
    @Column(nullable = false) private String name;
    @Column(name = "duration_minutes") private int durationMinutes;
    @Column(nullable = false) private double price;
    private boolean active = true;

    public SalonService() {}
    public SalonService(Long id, String category, String name, int durationMinutes, double price, boolean active) {
        this.id=id; this.category=category; this.name=name; this.durationMinutes=durationMinutes; this.price=price; this.active=active;
    }

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String v) { this.category = v; }
    public String getName() { return name; } public void setName(String v) { this.name = v; }
    public int getDurationMinutes() { return durationMinutes; } public void setDurationMinutes(int v) { this.durationMinutes = v; }
    public double getPrice() { return price; } public void setPrice(double v) { this.price = v; }
    public boolean isActive() { return active; } public void setActive(boolean v) { this.active = v; }

    public static SBuilder builder() { return new SBuilder(); }
    public static class SBuilder {
        private Long id; private String category, name; private int durationMinutes; private double price; private boolean active = true;
        public SBuilder id(Long v) { id=v; return this; }
        public SBuilder category(String v) { category=v; return this; }
        public SBuilder name(String v) { name=v; return this; }
        public SBuilder durationMinutes(int v) { durationMinutes=v; return this; }
        public SBuilder price(double v) { price=v; return this; }
        public SBuilder active(boolean v) { active=v; return this; }
        public SalonService build() { return new SalonService(id, category, name, durationMinutes, price, active); }
    }
}
