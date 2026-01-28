package com.example.storedata.controller;

import com.example.storedata.model.entity.StoreInventory;
import com.example.storedata.repo.StoreInventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class StoreInventoryController {
    @Autowired
    private StoreInventoryRepository inventoryRepo;

    @GetMapping("/all")
    public ResponseEntity<List<StoreInventory>> getAllInventory() {
        return ResponseEntity.ok(inventoryRepo.findAll());
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<StoreInventory>> getLowStock() {
        return ResponseEntity.ok(inventoryRepo.findItemsBelowMinimumStock());
    }
}
