package com.example.UserActivityAnalyticsAggregation.service;

import com.example.UserActivityAnalyticsAggregation.cache.CacheEntry;
import com.example.UserActivityAnalyticsAggregation.dto.ActivityRequest;
import org.springframework.stereotype.Service;

@Service
public class ActivityIngestionService {
    private CacheEntry cacheEntry;

    public ActivityIngestionService(CacheEntry cacheEntry) {
        this.cacheEntry = cacheEntry;
    }

    public void postActivity(ActivityRequest activityRequest){
        cacheEntry.put(activityRequest.getEventType(), activityRequest.getTimestamp());
    }
}
