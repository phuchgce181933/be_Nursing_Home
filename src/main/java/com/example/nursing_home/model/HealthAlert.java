package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "health_alert")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthAlert {
    // cách cáo các chỉ số bất thường
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Resident resident;

    private String type;
    // HEART_RATE_HIGH, SPO2_LOW...

    private String message;

    private Double value;

    private LocalDateTime createdAt;

    private Boolean handled;
}
