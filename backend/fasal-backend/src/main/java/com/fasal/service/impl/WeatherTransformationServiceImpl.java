package com.fasal.service.impl;

import com.fasal.dto.nasa.NasaParameterDTO;
import com.fasal.dto.nasa.NasaPowerResponseDTO;
import com.fasal.entity.WeatherDaily;
import com.fasal.service.WeatherTransformationService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherTransformationServiceImpl implements WeatherTransformationService {

    @Override
    public List<WeatherDaily> transform(
            String districtCode,
            NasaPowerResponseDTO response) {
        List<WeatherDaily> list = new ArrayList<>();
        NasaParameterDTO parameter =
                response.getProperties().getParameter();

        for(String date: parameter.getT2M().keySet()){
            WeatherDaily weather = WeatherDaily.builder()
                    .districtCode(districtCode)
                    .date(date)
                    .t2m(parameter.getT2M().get(date))
                    .t2mMax(parameter.getT2M_MAX().get(date))
                    .t2mMin(parameter.getT2M_MIN().get(date))
                    .rh2m(parameter.getRH2M().get(date))
                    .rainfall(parameter.getPRECTOTCORR().get(date))
                    .windSpeed(parameter.getWS2M().get(date))
                    .build();

            list.add(weather);
        }
        return list;
    };
}
