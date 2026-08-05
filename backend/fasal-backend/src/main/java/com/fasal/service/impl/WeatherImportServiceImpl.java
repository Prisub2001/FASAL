package com.fasal.service.impl;

import com.fasal.client.NasaPowerClient;
import com.fasal.dto.nasa.NasaPowerResponseDTO;
import com.fasal.dto.request.WeatherImportRequest;
import com.fasal.entity.DistrictMaster;
import com.fasal.entity.WeatherDaily;
import com.fasal.exception.DuplicateWeatherDataException;
import com.fasal.repository.DistrictMasterRepositry;
import com.fasal.repository.WeatherDailyRepository;
import com.fasal.service.WeatherImportService;
import com.fasal.service.WeatherTransformationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherImportServiceImpl implements WeatherImportService {
    private final NasaPowerClient nasaPowerClient;
    private final ObjectMapper objectMapper;
    private final WeatherTransformationService transformationService;
    private final WeatherDailyRepository repository;
    private final DistrictMasterRepositry districtRepository;

    @Override
    public void importWeather(String districtCode, WeatherImportRequest request) throws Exception{
        DistrictMaster district = districtRepository.findByDistrictCode(districtCode)
                .orElseThrow(()-> new RuntimeException("District not found"));

        String json = nasaPowerClient.getWeatherData(
                district.getLatitude(),
                district.getLongitude(),
                request.getStartDate(),
                request.getEndDate()
        );

        NasaPowerResponseDTO response = objectMapper.readValue(
                json,
                NasaPowerResponseDTO.class
        );

        List<WeatherDaily> weatherList = transformationService.transform(
                districtCode,
                response
        );

        repository.saveAll(weatherList);
    }

    int imported = 0;
    int skipped = 0;
    int failed = 0;
    @Override
    public void importAllWeather(WeatherImportRequest request) throws Exception{
        List<DistrictMaster> districts = districtRepository.findAll();

        for(DistrictMaster district : districts){
            try{
                importWeather(
                        district.getDistrictCode(),
                        request
                );
                imported++;
                System.out.println("Imported : " + district.getDistrictCode());
            } catch (DuplicateWeatherDataException ex){
                skipped++;
                System.out.println("Skipped : " + district.getDistrictCode());
            } catch (Exception ex){
                failed++;
                System.out.println("Failed : " + district.getDistrictCode());
            }
        }
        System.out.println("--------------------------------");
        System.out.println("Import Completed");
        System.out.println("Imported : " + imported);
        System.out.println("Skipped  : " + skipped);
        System.out.println("Failed   : " + failed);
        System.out.println("--------------------------------");
    }
}
