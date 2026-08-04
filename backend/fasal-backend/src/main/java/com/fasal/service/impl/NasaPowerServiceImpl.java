package com.fasal.service.impl;

import com.fasal.client.NasaPowerClient;
import com.fasal.service.NasaPowerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NasaPowerServiceImpl implements NasaPowerService {
    private final NasaPowerClient nasaPowerClient;

    @Override
    public String fetchWeather(){
        return nasaPowerClient.getWeatherData(
                27.92668042,
                78.06528634,
                "20260101",
                "20260110"
        );
    }
}
