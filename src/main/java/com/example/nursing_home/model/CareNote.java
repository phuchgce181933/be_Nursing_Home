package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.CareNoteType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "care_note")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CareNote {
    // ghi chú khi chăm sóc người bệnh
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // người cao tuổi
    @ManyToOne
    private Resident resident;

    // người ghi (nurse / caregiver)
    @ManyToOne
    private User createdBy;

    // loại ghi chú
    @Enumerated(EnumType.STRING)
    private CareNoteType type;

    // nội dung
    @Column(columnDefinition = "TEXT")
    private String content;

    // thời gian ghi nhận
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}