package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "activity_category")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityCategory {
    // phân loại các hoạt động của bệnh nhân
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Thể dục, giải trí, trị liệu...

    private String description;
}
