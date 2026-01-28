package com.example.storedata.repo;

import com.example.storedata.model.entity.StoreInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoreInventoryRepository extends JpaRepository<StoreInventory, Long> {
    Optional<StoreInventory> findByItemId(Long itemId);
    @Query("SELECT s FROM StoreInventory s WHERE s.currentStock < s.minimumStock")
    List<StoreInventory> findItemsBelowMinimumStock();

//    List<StoreInventory> findByCurrentStockLessThanMinimumStock();
}