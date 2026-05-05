package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "resident")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resident {
    // quản lý người bệnh
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mã bệnh nhân (có thể generate riêng thay vì dùng id)
    @Column(unique = true, nullable = false)
    private String patientCode;

    // Họ tên
    @Column(nullable = false)
    private String fullName;

    // Ngày sinh
    private LocalDate dob;

    // Giới tính
    private String gender;

    // CCCD / CMND
    @Column(unique = true)
    private String identityNumber;

    // Địa chỉ
    private String address;

    //còn lưu trú hay đã vào với hệ thống
    private Boolean active;
    // SĐT
    private String phone;

    // Người thân liên hệ
    private String emergencyContactName;

    private String emergencyContactPhone;

    // Quan hệ (con, cháu...)
    private String emergencyContactRelation;

    // Bảo hiểm y tế
    private Boolean hasInsurance;

    private String insuranceCode;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
