package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "billing")
@Data
public class ReportBilling {
    // báo cáo lịch sử tài chính (db này cần xem lại)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String type; // SERVICE, ROOM...

    private LocalDateTime createdAt;

    @ManyToOne
    private Resident resident;
}
