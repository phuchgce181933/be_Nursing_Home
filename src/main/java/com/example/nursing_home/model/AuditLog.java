package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.AuditActionType;
import com.example.nursing_home.model.Enum.AuditEntityType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private AuditEntityType entityType;

    private Long entityId;

    @ManyToOne
    private User performedBy;

    @Enumerated(EnumType.STRING)
    private AuditActionType action;

    private LocalDateTime performedAt;

    @Column(columnDefinition = "TEXT")
    private String details;

    @Column(columnDefinition = "TEXT")
    private String changedData;
}
