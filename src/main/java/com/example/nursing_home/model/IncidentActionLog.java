package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "incident_action_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncidentActionLog {
    // lịch sử lý sự cố
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Incident incident;

    @ManyToOne
    private User actionBy;

    private String action;
    // CREATED, UPDATED, RESOLVED...

    private String note;

    private LocalDateTime actionAt;
}
