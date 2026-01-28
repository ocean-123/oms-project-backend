package com.example.storedata.model.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "store_inventory")
public class StoreInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_id", unique = true)
    private Items item;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(name = "current_stock")
    private Integer currentStock;

    @Column(name = "minimum_stock")
    private Integer minimumStock;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    // Getters and Setters
}
