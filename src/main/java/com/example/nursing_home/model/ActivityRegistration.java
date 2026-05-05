package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.ActivityRegistrationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "activity_registration")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityRegistration {
    // đăng ký tham gia các hoạt động
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Resident resident;

    @ManyToOne
    private ActivitySchedule schedule;

    private LocalDateTime registeredAt;

    @Enumerated(EnumType.STRING)
    private ActivityRegistrationStatus status;
}
