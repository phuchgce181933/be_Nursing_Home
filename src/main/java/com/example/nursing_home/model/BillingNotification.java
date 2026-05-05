package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "billing_notification")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingNotification {
    //dùng cho:
    //hóa đơn mới
    //nhắc thanh toán
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Invoice invoice;

    private Long userId; // family / manager

    private String message;

    private String type;
    // NEW_INVOICE, REMINDER

    private Boolean sent;

    private LocalDateTime sentAt;
}
