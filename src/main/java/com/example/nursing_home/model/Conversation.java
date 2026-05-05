package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.ConversationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "conversation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conversation {
    // tạo cuộc trò chuyện
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    // SUPPORT, CHAT

    private String title; // tiêu đề yêu cầu

    @ManyToOne
    private Resident resident;

    @Enumerated(EnumType.STRING)
    private ConversationStatus status;
    // OPEN, CLOSED

    @ManyToOne
    private User createdBy; // family tạo

    private LocalDateTime createdAt;
}
