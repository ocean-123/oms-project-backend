package com.example.storedata.controller;

import com.example.storedata.model.entity.OfficeActivity;
import com.example.storedata.repo.OfficeActivityRepository;
import com.example.storedata.service.OfficeActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/office-activity")
@CrossOrigin(origins = "*")
public class OfficeActivityController {
    @Autowired
    private OfficeActivityService service;

    @Autowired
    private OfficeActivityRepository officeActivityRepository;

    @PostMapping("/issue")
    public ResponseEntity<OfficeActivity> issueItem(@RequestBody OfficeActivity activity) {
        return ResponseEntity.ok(service.issueItemToEmployee(activity));
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<List<OfficeActivity>> getByEmployee(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEmployeeActivities(id));
    }
    @GetMapping("/all")
    public ResponseEntity<List<OfficeActivity>> getAllActivities() {
        // Return all activities sorted by issue date descending
        List<OfficeActivity> activities = officeActivityRepository
                .findAll(Sort.by(Sort.Direction.DESC, "issueDate"));
        return ResponseEntity.ok(activities);
    }
}