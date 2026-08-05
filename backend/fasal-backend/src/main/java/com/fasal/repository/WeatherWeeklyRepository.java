package com.fasal.repository;

import com.fasal.entity.WeatherWeekly;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WeatherWeeklyRepository extends MongoRepository<WeatherWeekly, String> {
}
