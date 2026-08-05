package com.fasal.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "weather_weekly")
@CompoundIndex(
        name = "district_year_week_idx",
        def = "{'districtCode':1, 'year':1, 'week':1}",
        unique = true
)
public class WeatherWeekly {
    @Id
    private String id;
    private String districtCode;
    private Integer year;
    private Integer week;
    private Double rainfall;
    private Double rh2m;
    private Double t2m;
    private Double t2mMax;
    private Double t2mMin;
    private Double windSpeed;
}
