package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "incident_type")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncidentType {
    // tạo báo cáo khi phát sinh sự cố
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // FALL, HEART_ALERT, FIRE...

    private String description;
}
