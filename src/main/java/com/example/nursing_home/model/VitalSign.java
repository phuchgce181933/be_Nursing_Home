package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "vital_sign")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VitalSign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Resident resident;

    // huyết áp
    private Integer systolic;   // tâm thu
    private Integer diastolic;  // tâm trương

    // đường huyết
    private Double bloodSugar;

    // nhịp tim
    private Integer heartRate;

    // nhiệt độ
    private Double temperature;

    // SpO2 (MAX30102)
    private Double spo2;

    // thêm linh hoạt
    private String note;

    private LocalDateTime recordedAt;
}
