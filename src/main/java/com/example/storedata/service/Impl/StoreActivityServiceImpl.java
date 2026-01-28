package com.example.storedata.service.Impl;

import com.example.storedata.model.entity.StoreActivity;
import com.example.storedata.model.entity.StoreInventory;
import com.example.storedata.repo.StoreActivityRepository;
import com.example.storedata.repo.StoreInventoryRepository;
import com.example.storedata.service.StoreActivityService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StoreActivityServiceImpl implements StoreActivityService {

    @Autowired
    private StoreActivityRepository storeActivityRepo;

    @Autowired
    private StoreInventoryRepository inventoryRepo;

    @Transactional
    public StoreActivity recordStoreActivity(StoreActivity activity) {
        StoreActivity saved = storeActivityRepo.save(activity);

        // Update inventory based on transaction type
        StoreInventory inventory = inventoryRepo.findByItemId(activity.getItem().getId())
                .orElse(new StoreInventory());

        if (activity.getTransactionType().equals("RECEIVED")) {
            inventory.setCurrentStock(
                    (inventory.getCurrentStock() != null ? inventory.getCurrentStock() : 0)
                            + activity.getQuantity()
            );
        } else if (activity.getTransactionType().equals("SENT")) {
            inventory.setCurrentStock(inventory.getCurrentStock() - activity.getQuantity());
        }

        inventory.setItem(activity.getItem());
        inventory.setCategory(activity.getCategory());
        inventory.setLastUpdated(LocalDateTime.now());
        inventoryRepo.save(inventory);

        return saved;
    }

    public List<StoreActivity> getAllStoreActivities() {
        return storeActivityRepo.findAll();
    }
}
