package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "chronic_disease")
@Data
public class ChronicDisease {
    // bệnh nền( nếu có)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // tiểu đường, cao huyết áp

    @ManyToOne
    private Resident resident;
}
