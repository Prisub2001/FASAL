package com.fasal.service;

import com.fasal.common.ApiResponse;

public interface HealthService {
    ApiResponse<String> getHealthStatus();
}
