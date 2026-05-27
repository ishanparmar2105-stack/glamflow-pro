package com.glamflow.controller;

import com.glamflow.model.Customer;
import com.glamflow.repository.CustomerRepository;
import com.glamflow.repository.AppointmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerRepository custRepo;
    private final AppointmentRepository apptRepo;

    public CustomerController(CustomerRepository custRepo, AppointmentRepository apptRepo) {
        this.custRepo = custRepo; this.apptRepo = apptRepo;
    }

    @GetMapping
    public List<Customer> list(@RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) return custRepo.findByNameContainingIgnoreCaseOrPhoneContaining(search, search);
        return custRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Customer customer) { return ResponseEntity.ok(custRepo.save(customer)); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Customer updated) {
        return custRepo.findById(id).map(c -> {
            c.setName(updated.getName()); c.setEmail(updated.getEmail()); c.setPhone(updated.getPhone());
            c.setTier(updated.getTier()); c.setNotes(updated.getNotes());
            return ResponseEntity.ok(custRepo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) { custRepo.deleteById(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/{id}/history")
    public ResponseEntity<?> history(@PathVariable Long id) { return ResponseEntity.ok(apptRepo.findByCustomerId(id)); }
}
