package com.karpishenko.authApi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserCreateDto {
    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String password;
}
