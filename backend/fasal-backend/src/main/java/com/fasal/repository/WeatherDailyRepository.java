package com.fasal.repository;

import com.fasal.entity.WeatherDaily;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WeatherDailyRepository extends MongoRepository<WeatherDaily, String> {
    boolean existsByDistrictCodeAndDate(
            String districtCode,
            String date
    );
}
