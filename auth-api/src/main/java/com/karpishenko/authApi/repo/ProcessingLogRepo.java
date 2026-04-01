package com.karpishenko.authApi.repo;

import com.karpishenko.authApi.entity.ProcessingLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcessingLogRepo extends JpaRepository<ProcessingLog, UUID> {

}
