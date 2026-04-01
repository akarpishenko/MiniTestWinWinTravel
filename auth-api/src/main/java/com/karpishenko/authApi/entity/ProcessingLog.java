package com.karpishenko.authApi.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "processing_log")
public class ProcessingLog {
    @Id
    @GeneratedValue
    private UUID id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
    @Column(name = "input_text")
    private String inputText;
    @Column(name = "output_text")
    private String outputText;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
