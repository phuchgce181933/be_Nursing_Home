package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.ActivityScheduleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "activity_schedule")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivitySchedule {
    // lịch hoạt động
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Activity activity;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    private ActivityScheduleStatus status;
}
