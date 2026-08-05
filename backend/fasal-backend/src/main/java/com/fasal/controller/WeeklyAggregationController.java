package com.fasal.controller;

import com.fasal.service.WeeklyAggregationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WeeklyAggregationController {
    private final WeeklyAggregationService service;

    @PostMapping("/api/v1/weather/aggregate")
    public String aggregate(){
        service.aggregateWeekly();
        return "Weekly Aggregation Completed";
    }
}
