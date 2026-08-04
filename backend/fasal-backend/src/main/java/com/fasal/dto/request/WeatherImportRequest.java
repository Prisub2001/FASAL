package com.fasal.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class WeatherImportRequest {
    @NotBlank
    private String startDate;

    @NotBlank
    private String endDate;
}
