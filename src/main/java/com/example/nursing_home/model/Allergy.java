package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "allergy")
@Data
public class Allergy {
    // ghi nhận bệnh nhân có dị ứng thuốc hay không
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String substance; // thuốc gì

    private String reaction; // phản ứng

    @ManyToOne
    private Resident resident;
}
