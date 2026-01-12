package com.example.UserActivityAnalyticsAggregation.service;

import com.example.UserActivityAnalyticsAggregation.cache.CacheEntry;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AnalyticsService {

    private CacheEntry cache;

    public AnalyticsService(CacheEntry cache) {
        this.cache = cache;
    }

    public Map<String, Integer> getData(String from, String to){
        return cache.getCount(from, to);
    }
}
