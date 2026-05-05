package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "activity_notification")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityNotification {
    // thông báo hoạt động
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private ActivitySchedule schedule;

    private String message;

    private LocalDateTime sentAt;
}
