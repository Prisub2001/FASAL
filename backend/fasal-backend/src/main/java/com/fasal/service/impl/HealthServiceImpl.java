package com.fasal.service.impl;

import com.fasal.common.ApiResponse;
import com.fasal.service.HealthService;
import com.fasal.util.ResponseBuilder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class HealthServiceImpl implements HealthService {

    @Override
    public ApiResponse<String> getHealthStatus(){
        return ResponseBuilder.success("Application is running successfully", "FASAL Backend");
    }
}
