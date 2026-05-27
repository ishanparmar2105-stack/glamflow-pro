package com.glamflow.repository;

import com.glamflow.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {
    List<InventoryItem> findByQuantityLessThanEqual(int quantity);
    List<InventoryItem> findByCategory(String category);
}
