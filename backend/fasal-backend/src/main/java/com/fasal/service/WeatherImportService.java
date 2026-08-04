package com.fasal.service;

import com.fasal.dto.request.WeatherImportRequest;

public interface WeatherImportService {
    void importWeather(String districtCode, WeatherImportRequest request) throws Exception;

    void importAllWeather(WeatherImportRequest request) throws Exception;
}
