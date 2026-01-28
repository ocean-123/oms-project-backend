package com.example.storedata.repo;

import com.example.storedata.model.entity.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemsRepository extends JpaRepository<Items, Long> {
    Optional<Items> findByItemCode(String itemCode);
    List<Items> findByCategoryId(Long categoryId);
    List<Items> findByItemNameContainingIgnoreCase(String itemName);
}
