package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "resident_contact")
@Data
public class ResidentContact {
    // quản lý thông tin liên hệ của người thân bệnh nhân
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String relation;

    @ManyToOne
    private Resident resident;
}
