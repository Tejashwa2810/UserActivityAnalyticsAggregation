package com.example.UserActivityAnalyticsAggregation.controller;

import com.example.UserActivityAnalyticsAggregation.service.AnalyticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AnalyticsController {

    private AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/analytics")
    public Map<String, Integer> getData(@RequestParam String from, @RequestParam String to){
        Map<String, Integer> result =  analyticsService.getData(from, to);
        return result;
    }

}
