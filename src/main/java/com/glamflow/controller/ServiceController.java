package com.glamflow.controller;

import com.glamflow.model.SalonService;
import com.glamflow.repository.ServiceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/services")
public class ServiceController {
    private final ServiceRepository svcRepo;
    public ServiceController(ServiceRepository svcRepo) { this.svcRepo = svcRepo; }

    @GetMapping
    public List<SalonService> list(@RequestParam(required = false) String category) {
        if (category != null) return svcRepo.findByCategory(category);
        return svcRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody SalonService service) { return ResponseEntity.ok(svcRepo.save(service)); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SalonService updated) {
        return svcRepo.findById(id).map(s -> {
            s.setName(updated.getName()); s.setCategory(updated.getCategory());
            s.setDurationMinutes(updated.getDurationMinutes()); s.setPrice(updated.getPrice()); s.setActive(updated.isActive());
            return ResponseEntity.ok(svcRepo.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) { svcRepo.deleteById(id); return ResponseEntity.noContent().build(); }
}
