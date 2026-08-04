package com.fasal.controller;

import com.fasal.service.NasaPowerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class NasaPowerController {
    private final NasaPowerService nasaPowerService;

    @GetMapping("/api/v1/nasa")
    public String weather(){
        return nasaPowerService.fetchWeather();
    }
}
