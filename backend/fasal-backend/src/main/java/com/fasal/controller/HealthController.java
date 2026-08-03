package com.fasal.controller;

import com.fasal.common.ApiResponse;
import com.fasal.exception.ResourceNotFoundException;
import com.fasal.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService){
        this.healthService = healthService;
    }

    @GetMapping("/")
    public String home(){
        return "Welcome to FASAL Backend";
    }

    @GetMapping("/api/v1/health")
    public ApiResponse<String> health(){
        return healthService.getHealthStatus();
    }

    @GetMapping("/api/v1/test-error")
    public String testError(){
        throw new ResourceNotFoundException("District not found");
    }
}
