package com.glamflow.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
public class Invoice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne @JoinColumn(name = "appointment_id") private Appointment appointment;
    private double subtotal;
    private double discount;
    @Column(name = "loyalty_redeemed") private int loyaltyRedeemed;
    @Column(name = "gst_amount") private double gstAmount;
    private double total;
    @Enumerated(EnumType.STRING) @Column(name = "payment_status") private PaymentStatus paymentStatus = PaymentStatus.UNPAID;
    @Column(name = "created_at") private LocalDateTime createdAt;

    public enum PaymentStatus { UNPAID, PAID, PARTIAL, REFUNDED }

    public Invoice() {}
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public Appointment getAppointment() { return appointment; } public void setAppointment(Appointment v) { this.appointment=v; }
    public double getSubtotal() { return subtotal; } public void setSubtotal(double v) { this.subtotal=v; }
    public double getDiscount() { return discount; } public void setDiscount(double v) { this.discount=v; }
    public int getLoyaltyRedeemed() { return loyaltyRedeemed; } public void setLoyaltyRedeemed(int v) { this.loyaltyRedeemed=v; }
    public double getGstAmount() { return gstAmount; } public void setGstAmount(double v) { this.gstAmount=v; }
    public double getTotal() { return total; } public void setTotal(double v) { this.total=v; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; } public void setPaymentStatus(PaymentStatus v) { this.paymentStatus=v; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public static IBuilder builder() { return new IBuilder(); }
    public static class IBuilder {
        private Invoice i = new Invoice();
        public IBuilder appointment(Appointment v) { i.appointment=v; return this; }
        public IBuilder subtotal(double v) { i.subtotal=v; return this; }
        public IBuilder discount(double v) { i.discount=v; return this; }
        public IBuilder loyaltyRedeemed(int v) { i.loyaltyRedeemed=v; return this; }
        public IBuilder gstAmount(double v) { i.gstAmount=v; return this; }
        public IBuilder total(double v) { i.total=v; return this; }
        public IBuilder paymentStatus(PaymentStatus v) { i.paymentStatus=v; return this; }
        public Invoice build() { return i; }
    }
}
