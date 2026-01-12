package com.example.UserActivityAnalyticsAggregation.controller;

import com.example.UserActivityAnalyticsAggregation.dto.ActivityRequest;
import com.example.UserActivityAnalyticsAggregation.service.ActivityIngestionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActivityController {
    private ActivityIngestionService activityIngestionService;

    public ActivityController(ActivityIngestionService activityIngestionService) {
        this.activityIngestionService = activityIngestionService;
    }

    @PostMapping("/activity")
    public void postActivity(@RequestBody ActivityRequest activityRequest){
        activityIngestionService.postActivity(activityRequest);
    }
}
