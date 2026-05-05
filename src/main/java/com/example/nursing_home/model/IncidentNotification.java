package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "incident_notification")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncidentNotification {
    // thông báo về sự cố
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Incident incident;

    private String recipientType;
    // STAFF, MANAGER, FAMILY

    private Long recipientId; // id user hoặc contact

    private String message;

    private Boolean sent;

    private LocalDateTime sentAt;
}
