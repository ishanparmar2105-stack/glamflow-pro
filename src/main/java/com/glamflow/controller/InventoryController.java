package com.glamflow.controller;

import com.glamflow.model.InventoryItem;
import com.glamflow.repository.InventoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {
    private final InventoryRepository invRepo;
    public InventoryController(InventoryRepository invRepo) { this.invRepo = invRepo; }

    @GetMapping
    public List<InventoryItem> list() { return invRepo.findAll(); }

    @GetMapping("/low-stock")
    public List<InventoryItem> lowStock() {
        return invRepo.findAll().stream().filter(i -> i.getQuantity() <= i.getReorderLevel()).toList();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody InventoryItem item) { return ResponseEntity.ok(invRepo.save(item)); }

    @PutMapping("/{id}/adjust")
    public ResponseEntity<?> adjust(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return invRepo.findById(id).map(item -> {
            item.setQuantity(((Number) body.get("quantity")).intValue());
            return ResponseEntity.ok(invRepo.save(item));
        }).orElse(ResponseEntity.notFound().build());
    }
}
