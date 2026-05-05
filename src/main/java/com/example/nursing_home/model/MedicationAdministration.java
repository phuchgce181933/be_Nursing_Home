package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.MedicationAdministrationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "medication_administration")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationAdministration {
    //Ghi nhận sử dụng thuốc
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private MedicationSchedule schedule;

    private LocalDateTime takenAt;

    @Enumerated(EnumType.STRING)
    private MedicationAdministrationStatus status;

    private String note;
}
