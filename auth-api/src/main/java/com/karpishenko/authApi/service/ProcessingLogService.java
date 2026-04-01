package com.karpishenko.authApi.service;

import com.karpishenko.authApi.dto.ProcessRequestDto;
import com.karpishenko.authApi.dto.ProcessResponseDto;
import com.karpishenko.authApi.dto.ProcessingLogDto;
import com.karpishenko.authApi.entity.ProcessingLog;
import com.karpishenko.authApi.entity.UserEntity;
import com.karpishenko.authApi.repo.ProcessingLogRepo;
import com.karpishenko.authApi.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProcessingLogService {
    private final UserRepo userRepo;
    private final ProcessingLogRepo processingLogRepo;
    private final RestTemplate restTemplate;

    @Value("${data-api.url}")
    private String dataApiUrl;

    @Value("${internal.token}")
    private String internalToken;

    public ProcessingLogDto process(String email, ProcessRequestDto request) {
        UserEntity user = userRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Internal-Token", internalToken);

        HttpEntity<ProcessRequestDto> httpEntity =
                new HttpEntity<>(request, headers);

        ResponseEntity<ProcessResponseDto> response = restTemplate.exchange(
                dataApiUrl + "/api/transform",
                HttpMethod.POST,
                httpEntity,
                ProcessResponseDto.class
        );

        String result = response.getBody().getResult();

        ProcessingLog log = new ProcessingLog();
        log.setUser(user);
        log.setInputText(request.getText());
        log.setOutputText(result);
        log.setCreatedAt(LocalDateTime.now());

        ProcessingLog processingLog = processingLogRepo.save(log);

        return new ProcessingLogDto(processingLog.getOutputText());
    }
}
