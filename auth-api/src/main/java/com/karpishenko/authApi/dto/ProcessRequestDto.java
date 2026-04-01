package com.karpishenko.authApi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProcessRequestDto {

    @NotBlank
    private String text;
}
