package com.example.storedata.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "store_activity")
public class StoreActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private Items item;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    @Column(name = "transaction_type")
    private String transactionType; // RECEIVED, SENT, IN_STOCK

    @Column(name = "source_type")
    private String sourceType; // VENDOR, BRANCH, INTERNAL

    @Column(name = "source_name")
    private String sourceName; // vendor/branch name

    @Column(name = "destination_type")
    private String destinationType; // BRANCH, EMPLOYEE

    @Column(name = "destination_name")
    private String destinationName;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "processed_by")
    private String processedBy; // admin username

    // Getters and Setters
}