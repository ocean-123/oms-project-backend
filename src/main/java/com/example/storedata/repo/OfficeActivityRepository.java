package com.example.storedata.repo;


import com.example.storedata.model.entity.OfficeActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OfficeActivityRepository extends JpaRepository<OfficeActivity, Long> {
    List<OfficeActivity> findByEmployeeId(Long employeeId);
    List<OfficeActivity> findByActivityType(String activityType);
    List<OfficeActivity> findByIssueDateBetween(LocalDateTime start, LocalDateTime end);
}