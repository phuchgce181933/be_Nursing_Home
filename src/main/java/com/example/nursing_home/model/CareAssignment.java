package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "care_assignment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CareAssignment {
    // gán bác sĩ hoặc điều dưỡng vào lịch khám ở bảng CareSchedule
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private CareSchedule schedule;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private UserRole role;
    // DOCTOR hoặc NURSE,...
}
