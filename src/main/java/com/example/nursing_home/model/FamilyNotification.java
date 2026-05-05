package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "family_notification")
@Data
public class FamilyNotification {
    // thông báo cho người nhà bịnh nhân
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long familyUserId;

    private String message;

    @Column(name = "is_read")
    private Boolean isRead;

    private LocalDateTime createdAt;
}
