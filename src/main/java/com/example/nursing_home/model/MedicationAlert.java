package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "medication_alert")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationAlert {
    // Nhắc & cảnh báo uống thuốc( chắc là kiểu ghi nhận lại khi quá giờ và ghi lại khứa nào quên cho bệnh nhân ún thuocó)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private MedicationSchedule schedule;

    private String message;

    private LocalDateTime alertTime;

    private Boolean sent;
}
