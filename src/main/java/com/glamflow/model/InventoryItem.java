package com.glamflow.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "inventory")
public class InventoryItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    private String sku;
    private String category;
    private int quantity;
    @Column(name = "reorder_level") private int reorderLevel;
    @Column(name = "cost_price") private double costPrice;
    @Column(name = "sell_price") private double sellPrice;
    @Column(name = "expiry_date") private LocalDate expiryDate;

    public InventoryItem() {}

    public Long getId() { return id; } public void setId(Long v) { this.id=v; }
    public String getName() { return name; } public void setName(String v) { this.name=v; }
    public String getSku() { return sku; } public void setSku(String v) { this.sku=v; }
    public String getCategory() { return category; } public void setCategory(String v) { this.category=v; }
    public int getQuantity() { return quantity; } public void setQuantity(int v) { this.quantity=v; }
    public int getReorderLevel() { return reorderLevel; } public void setReorderLevel(int v) { this.reorderLevel=v; }
    public double getCostPrice() { return costPrice; } public void setCostPrice(double v) { this.costPrice=v; }
    public double getSellPrice() { return sellPrice; } public void setSellPrice(double v) { this.sellPrice=v; }
    public LocalDate getExpiryDate() { return expiryDate; } public void setExpiryDate(LocalDate v) { this.expiryDate=v; }

    public static IIBuilder builder() { return new IIBuilder(); }
    public static class IIBuilder {
        private InventoryItem i = new InventoryItem();
        public IIBuilder name(String v) { i.name=v; return this; }
        public IIBuilder sku(String v) { i.sku=v; return this; }
        public IIBuilder category(String v) { i.category=v; return this; }
        public IIBuilder quantity(int v) { i.quantity=v; return this; }
        public IIBuilder reorderLevel(int v) { i.reorderLevel=v; return this; }
        public IIBuilder costPrice(double v) { i.costPrice=v; return this; }
        public IIBuilder sellPrice(double v) { i.sellPrice=v; return this; }
        public IIBuilder expiryDate(LocalDate v) { i.expiryDate=v; return this; }
        public InventoryItem build() { return i; }
    }
}
