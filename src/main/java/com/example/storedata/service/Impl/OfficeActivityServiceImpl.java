package com.example.storedata.service.Impl;

import com.example.storedata.model.entity.OfficeActivity;
import com.example.storedata.model.entity.StoreInventory;
import com.example.storedata.repo.OfficeActivityRepository;
import com.example.storedata.repo.StoreInventoryRepository;
import com.example.storedata.service.OfficeActivityService;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OfficeActivityServiceImpl implements OfficeActivityService {


    @Autowired
    private OfficeActivityRepository activityRepo;

    @Autowired
    private StoreInventoryRepository inventoryRepo;

    @Transactional
    public OfficeActivity issueItemToEmployee(OfficeActivity activity) {
        // Save activity
        OfficeActivity saved = activityRepo.save(activity);

        // Update inventory
        StoreInventory inventory = inventoryRepo.findByItemId(activity.getItem().getId())
                .orElseThrow(() -> new RuntimeException("Item not in inventory"));
        inventory.setCurrentStock(inventory.getCurrentStock() - activity.getQuantity());
        inventory.setLastUpdated(LocalDateTime.now());
        inventoryRepo.save(inventory);

        return saved;
    }

    public List<OfficeActivity> getEmployeeActivities(Long employeeId) {
        return activityRepo.findByEmployeeId(employeeId);
    }
}
