package com.glamflow.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne @JoinColumn(name = "invoice_id") private Invoice invoice;
    private double amount;
    private String method;
    @Column(name = "transaction_ref") private String transactionRef;
    @Column(name = "paid_at") private LocalDateTime paidAt;

    public Payment() {}
    @PrePersist protected void onCreate() { paidAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public Invoice getInvoice() { return invoice; } public void setInvoice(Invoice v) { this.invoice=v; }
    public double getAmount() { return amount; } public void setAmount(double v) { this.amount=v; }
    public String getMethod() { return method; } public void setMethod(String v) { this.method=v; }
    public String getTransactionRef() { return transactionRef; } public void setTransactionRef(String v) { this.transactionRef=v; }

    public static PBuilder builder() { return new PBuilder(); }
    public static class PBuilder {
        private Payment p = new Payment();
        public PBuilder invoice(Invoice v) { p.invoice=v; return this; }
        public PBuilder amount(double v) { p.amount=v; return this; }
        public PBuilder method(String v) { p.method=v; return this; }
        public PBuilder transactionRef(String v) { p.transactionRef=v; return this; }
        public Payment build() { return p; }
    }
}
