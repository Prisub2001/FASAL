package com.fasal.service.impl;

import com.fasal.common.ApiResponse;
import com.fasal.service.HealthService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class HealthServiceImpl implements HealthService {

    @Override
    public ApiResponse<String> getHealthStatus(){
        return new ApiResponse<>(
                true,
                "Application is running successfully",
                "FASAL Backend",
                LocalDateTime.now()
        );
    }
}
