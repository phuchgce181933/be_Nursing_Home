package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.MedicationScheduleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "medication_schedule")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationSchedule {
    // lịch uống thuốc
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private PrescriptionDetail prescriptionDetail;

    private LocalDate date;

    private LocalTime time;

    @Enumerated(EnumType.STRING)
    private MedicationScheduleStatus status;
}