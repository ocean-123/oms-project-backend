package com.example.storedata.controller;

import com.example.storedata.model.entity.OfficeActivity;
import com.example.storedata.service.OfficeActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/office-activity")
@CrossOrigin(origins = "*")
public class OfficeActivityController {
    @Autowired
    private OfficeActivityService service;

    @PostMapping("/issue")
    public ResponseEntity<OfficeActivity> issueItem(@RequestBody OfficeActivity activity) {
        return ResponseEntity.ok(service.issueItemToEmployee(activity));
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<List<OfficeActivity>> getByEmployee(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEmployeeActivities(id));
    }
}