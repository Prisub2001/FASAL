package com.fasal.service.impl;

import com.fasal.entity.WeatherDaily;
import com.fasal.entity.WeatherWeekly;
import com.fasal.repository.WeatherDailyRepository;
import com.fasal.repository.WeatherWeeklyRepository;
import com.fasal.service.WeeklyAggregationService;
import com.fasal.util.WeekUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeeklyAggregationServiceImpl implements WeeklyAggregationService {
    private final WeatherDailyRepository dailyRepository;
    private final WeatherWeeklyRepository weeklyRepository;

    @Override
    public void aggregateWeekly(){
        List<WeatherDaily> dailyList =
                dailyRepository.findAllByOrderByDistrictCodeAscDateAsc();

        Map<String, List<WeatherDaily>> districtWiseData =
                dailyList.stream()
                                .collect(Collectors.groupingBy(
                                        WeatherDaily::getDistrictCode,
                                        LinkedHashMap::new,
                                        Collectors.toList()
                                ));

        System.out.println("Total Daily Records : " + dailyList.size());

        List<WeatherWeekly> weeklyList = new ArrayList<>();

       districtWiseData.forEach((district, records)->{
           List<List<WeatherDaily>> weeks = WeekUtil.splitIntoWeeks(records);
           int week = 1;

           for(List<WeatherDaily> weeklyData : weeks){
               double rainfall = weeklyData.stream()
                       .mapToDouble(WeatherDaily::getRainfall)
                       .sum();

               double rh2m = weeklyData.stream()
                       .mapToDouble(WeatherDaily::getRh2m)
                       .average()
                       .orElse(0);

               double t2m = weeklyData.stream()
                       .mapToDouble(WeatherDaily::getT2m)
                       .average()
                       .orElse(0);

               double t2mMax = weeklyData.stream()
                       .mapToDouble(WeatherDaily::getT2mMax)
                       .average()
                       .orElse(0);

               double t2mMin = weeklyData.stream()
                       .mapToDouble(WeatherDaily::getT2mMin)
                       .average()
                       .orElse(0);

               double wind = weeklyData.stream()
                       .mapToDouble(WeatherDaily::getWindSpeed)
                       .average()
                       .orElse(0);

               System.out.println(
                       district + " Week : " + week + " Rainfall : " + rainfall
               );

               WeatherWeekly weekly = WeatherWeekly.builder()
                       .districtCode(district)
                       .year(Integer.parseInt(
                               weeklyData.getFirst()
                                       .getDate()
                                       .substring(0,4)
                       ))
                       .week(week)
                       .rainfall(rainfall)
                       .rh2m(rh2m)
                       .t2m(t2m)
                       .t2mMax(t2mMax)
                       .t2mMin(t2mMin)
                       .windSpeed(wind)
                       .build();

               weeklyList.add(weekly);
               week++;
           }
       });

       weeklyRepository.deleteAll();
       weeklyRepository.saveAll(weeklyList);

       System.out.println("Weekly Records Saved : " + weeklyList.size());
    }
}
