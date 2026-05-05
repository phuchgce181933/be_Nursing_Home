package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.CareStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "care_schedule")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CareSchedule {
    // tạo lịch khám bệnh cho bệnh nhân
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Resident resident;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private String purpose;

    private String note;

    @Enumerated(EnumType.STRING)
    private CareStatus status;

    private LocalDateTime createdAt;
}