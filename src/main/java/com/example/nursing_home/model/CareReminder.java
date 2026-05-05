package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "care_reminder")
@Data
public class CareReminder {
    // nhắc lịch khám
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private CareSchedule schedule;

    private LocalDateTime remindAt;

    private String message;

    private Boolean sent;
}
