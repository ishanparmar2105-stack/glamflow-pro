package com.glamflow.repository;

import com.glamflow.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
    List<Appointment> findByStylistIdAndStartTimeBetween(Long stylistId, LocalDateTime start, LocalDateTime end);
    List<Appointment> findByCustomerId(Long customerId);
    List<Appointment> findByStatus(Appointment.Status status);
}
