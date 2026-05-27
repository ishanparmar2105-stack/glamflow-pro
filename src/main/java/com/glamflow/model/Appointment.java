package com.glamflow.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne @JoinColumn(name = "customer_id") private Customer customer;
    @ManyToOne @JoinColumn(name = "stylist_id") private User stylist;
    @ManyToOne @JoinColumn(name = "service_id") private SalonService service;
    @Column(name = "start_time", nullable = false) private LocalDateTime startTime;
    @Column(name = "end_time") private LocalDateTime endTime;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private Status status = Status.PENDING;
    @Column(columnDefinition = "TEXT") private String notes;
    @ManyToOne @JoinColumn(name = "created_by") private User createdBy;

    public enum Status { PENDING, CONFIRMED, ARRIVED, IN_PROGRESS, COMPLETED, CANCELLED, NO_SHOW }

    public Appointment() {}

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; } public void setCustomer(Customer v) { this.customer = v; }
    public User getStylist() { return stylist; } public void setStylist(User v) { this.stylist = v; }
    public SalonService getService() { return service; } public void setService(SalonService v) { this.service = v; }
    public LocalDateTime getStartTime() { return startTime; } public void setStartTime(LocalDateTime v) { this.startTime = v; }
    public LocalDateTime getEndTime() { return endTime; } public void setEndTime(LocalDateTime v) { this.endTime = v; }
    public Status getStatus() { return status; } public void setStatus(Status v) { this.status = v; }
    public String getNotes() { return notes; } public void setNotes(String v) { this.notes = v; }
    public User getCreatedBy() { return createdBy; } public void setCreatedBy(User v) { this.createdBy = v; }

    public static ABuilder builder() { return new ABuilder(); }
    public static class ABuilder {
        private Appointment a = new Appointment();
        public ABuilder customer(Customer v) { a.customer=v; return this; }
        public ABuilder stylist(User v) { a.stylist=v; return this; }
        public ABuilder service(SalonService v) { a.service=v; return this; }
        public ABuilder startTime(LocalDateTime v) { a.startTime=v; return this; }
        public ABuilder endTime(LocalDateTime v) { a.endTime=v; return this; }
        public ABuilder status(Status v) { a.status=v; return this; }
        public ABuilder notes(String v) { a.notes=v; return this; }
        public ABuilder createdBy(User v) { a.createdBy=v; return this; }
        public Appointment build() { return a; }
    }
}
