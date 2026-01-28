package com.example.storedata.controller;

import com.example.storedata.model.entity.StoreActivity;
import com.example.storedata.service.StoreActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/store-activity")
@CrossOrigin(origins = "*")
public class StoreActivityController {
    @Autowired
    private StoreActivityService service;

    @PostMapping("/record")
    public ResponseEntity<StoreActivity> recordActivity(@RequestBody StoreActivity activity) {
        return ResponseEntity.ok(service.recordStoreActivity(activity));
    }

    @GetMapping("/all")
    public ResponseEntity<List<StoreActivity>> getAllActivities() {
        return ResponseEntity.ok(service.getAllStoreActivities());
    }
}
