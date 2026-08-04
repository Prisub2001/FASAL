package com.fasal.controller;

import com.fasal.dto.request.WeatherImportRequest;
import com.fasal.service.WeatherImportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WeatherImportController {
    private final WeatherImportService service;

    @PostMapping("/api/v1/weather/import/{districtCode}")
    public String importWeather(@PathVariable String districtCode,
                                @RequestBody WeatherImportRequest request) throws Exception{
        service.importWeather(districtCode, request);
        return "Weather Imported Successfully";
    }

    @PostMapping("api/v1/weather/import/all")
    public String importAllWeather(@RequestBody WeatherImportRequest request) throws Exception{
        service.importAllWeather(request);
        return "All District Weather Imported Successfully";
    }
}
