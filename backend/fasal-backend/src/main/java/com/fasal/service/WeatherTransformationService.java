package com.fasal.service;

import com.fasal.dto.nasa.NasaPowerResponseDTO;
import com.fasal.entity.WeatherDaily;

import java.util.List;

public interface WeatherTransformationService {
    List<WeatherDaily> transform(
            String disrictCode,
            NasaPowerResponseDTO response
    );
}
