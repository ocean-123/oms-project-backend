package com.example.storedata.repo;

import com.example.storedata.model.entity.StoreActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface StoreActivityRepository extends JpaRepository<StoreActivity, Long> {
    List<StoreActivity> findByTransactionType(String transactionType);
    List<StoreActivity> findBySourceName(String sourceName);
    List<StoreActivity> findByTransactionDateBetween(LocalDateTime start, LocalDateTime end);
}
