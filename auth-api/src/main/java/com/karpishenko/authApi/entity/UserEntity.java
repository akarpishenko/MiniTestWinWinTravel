package com.karpishenko.authApi.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue
    private UUID id;
    @Column(unique = true)
    private String email;
    @Column(name = "password_hash")
    private String passwordHash;
}
