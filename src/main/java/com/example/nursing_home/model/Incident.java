package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.IncidentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "incident")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Incident {
    // tạo chi tiết báo cáo
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private IncidentType type;

    @ManyToOne
    private Resident resident; // nếu liên quan bệnh nhân

    @ManyToOne
    private Room room; // vị trí xảy ra

    private String description;

    private LocalDateTime occurredAt; // thời gian xảy ra

    // người báo cáo (staff)
    @ManyToOne
    @JoinColumn(name = "reported_by")
    private User reportedBy;

    // người xử lý chính
    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    private LocalDateTime createdAt;
}
