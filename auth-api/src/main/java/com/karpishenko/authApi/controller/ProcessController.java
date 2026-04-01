package com.karpishenko.authApi.controller;

import com.karpishenko.authApi.dto.ProcessRequestDto;
import com.karpishenko.authApi.dto.ProcessingLogDto;
import com.karpishenko.authApi.service.ProcessingLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/process")
@RequiredArgsConstructor
public class ProcessController {
    private final ProcessingLogService processingLogService;

    @PostMapping
    public ProcessingLogDto process(Authentication authentication,
                                    @Valid @RequestBody ProcessRequestDto request) {
        return processingLogService.process(authentication.getName(), request);
    }
}
