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
@Document(collection = "weather_daily")
@CompoundIndex(
        name="district_date_idx",
        def = "{'districtCode':1, 'date':1}",
        unique = true
)
public class WeatherDaily {
    @Id
    private String id;
    private String districtCode;
    private String date;
    private Double t2m;
    private Double t2mMax;
    private Double t2mMin;
    private Double rh2m;
    private Double rainfall;
    private Double windSpeed;
}
