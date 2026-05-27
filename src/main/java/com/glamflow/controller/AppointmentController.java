package com.glamflow.controller;

import com.glamflow.model.Appointment;
import com.glamflow.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
    private final AppointmentRepository apptRepo;
    private final CustomerRepository custRepo;
    private final ServiceRepository svcRepo;
    private final UserRepository userRepo;

    public AppointmentController(AppointmentRepository apptRepo, CustomerRepository custRepo, ServiceRepository svcRepo, UserRepository userRepo) {
        this.apptRepo = apptRepo; this.custRepo = custRepo; this.svcRepo = svcRepo; this.userRepo = userRepo;
    }

    @GetMapping
    public List<Appointment> list(@RequestParam(required = false) String date, @RequestParam(required = false) Long stylistId) {
        if (date != null) {
            LocalDate d = LocalDate.parse(date);
            LocalDateTime start = d.atStartOfDay();
            LocalDateTime end = d.plusDays(1).atStartOfDay();
            if (stylistId != null) return apptRepo.findByStylistIdAndStartTimeBetween(stylistId, start, end);
            return apptRepo.findByStartTimeBetween(start, end);
        }
        return apptRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        var appt = Appointment.builder()
                .customer(custRepo.findById(toLong(body.get("customerId"))).orElse(null))
                .stylist(userRepo.findById(toLong(body.get("stylistId"))).orElse(null))
                .service(svcRepo.findById(toLong(body.get("serviceId"))).orElse(null))
                .startTime(LocalDateTime.parse((String) body.get("startTime")))
                .endTime(body.containsKey("endTime") ? LocalDateTime.parse((String) body.get("endTime")) : null)
                .status(Appointment.Status.PENDING)
                .notes((String) body.getOrDefault("notes", ""))
                .build();
        return ResponseEntity.ok(apptRepo.save(appt));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return apptRepo.findById(id).map(a -> {
            a.setStatus(Appointment.Status.valueOf(body.get("status")));
            return ResponseEntity.ok(apptRepo.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    private Long toLong(Object val) {
        if (val instanceof Number) return ((Number) val).longValue();
        return Long.parseLong(val.toString());
    }
}
