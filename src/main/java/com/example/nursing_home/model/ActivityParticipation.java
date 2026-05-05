package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "activity_participation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityParticipation {
    // ghi nhận kết quả hoạt động
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private ActivityRegistration registration;

    private Boolean attended; // có tham gia không

    private String result; // hoàn thành, bỏ giữa chừng...

    private String note;
}
