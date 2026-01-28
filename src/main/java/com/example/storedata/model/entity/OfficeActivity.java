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
@Table(name = "office_activity")
public class OfficeActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private Items item;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(name = "activity_type")
    private String activityType; // STATIONARY, MOBILE_PACK, LOAN, etc.

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "amount")
    private Double amount; // for employee borrowing

    @Column(name = "issue_date")
    private LocalDateTime issueDate;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "issued_by")
    private String issuedBy; // admin username

}