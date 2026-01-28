package com.example.storedata.controller;

import com.example.storedata.model.entity.Items;
import com.example.storedata.service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
public class ItemsController {
    @Autowired
    private ItemsService itemsService;

    @PostMapping
    public ResponseEntity<Items> createItem(@RequestBody Items item) {
        return ResponseEntity.ok(itemsService.createItem(item));
    }

    @GetMapping
    public ResponseEntity<List<Items>> getAllItems() {
        return ResponseEntity.ok(itemsService.getAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Items> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemsService.getItemById(id));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Items>> getItemsByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(itemsService.getItemsByCategory(categoryId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Items>> searchItems(@RequestParam String name) {
        return ResponseEntity.ok(itemsService.searchItemsByName(name));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Items> updateItem(@PathVariable Long id, @RequestBody Items item) {
        return ResponseEntity.ok(itemsService.updateItem(id, item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        itemsService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
