package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "area_assignment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AreaAssignment {
    // quản lý xem bệnh nhân đang ở phòng nào
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Room room;

    private LocalDate startDate;

    private LocalDate endDate;
}