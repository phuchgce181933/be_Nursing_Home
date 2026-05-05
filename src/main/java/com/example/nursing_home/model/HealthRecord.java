package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "health_record")
@Data
public class HealthRecord {
    // tình trạng sức khỏe ban đầu
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Resident resident;

    private Double height;
    private Double weight;

    private String bloodPressure;
    private Integer heartRate;

    private String notes;
}
