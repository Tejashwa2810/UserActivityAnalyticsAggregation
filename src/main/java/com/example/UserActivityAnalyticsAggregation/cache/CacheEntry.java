package com.example.UserActivityAnalyticsAggregation.cache;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CacheEntry {

    private static final long TTL_MILLIS = 3_600_000;

    private final ConcurrentHashMap<
            AnalyticsCache,
            AnalyticsMetaData
            > cache = new ConcurrentHashMap<>();

    public void put(String eventType, String timestamp) {

        AnalyticsCache key =
                new AnalyticsCache(eventType, timestamp);

        cache.compute(key, (k, existing) -> {

            // If entry exists and is still valid
            if (existing != null && !existing.isExpired()) {
                existing.increment();
                return existing;
            }

            // Create new metadata
            AnalyticsMetaData metaData =
                    new AnalyticsMetaData(
                            System.currentTimeMillis() + TTL_MILLIS
                    );

            metaData.increment();
            return metaData;
        });
    }

    public Map<String, Integer> getCount(String from, String to) {
        Map<String, Integer> sourceMap = new HashMap<>();

        long fromTs = Long.parseLong(from);
        long toTs = Long.parseLong(to);

        for(Map.Entry<AnalyticsCache, AnalyticsMetaData> entry : cache.entrySet()){
            AnalyticsCache analyticsCache = entry.getKey();
            AnalyticsMetaData analyticsMetaData = entry.getValue();

            if(analyticsMetaData.isExpired()){
                cache.remove(analyticsCache);
                continue;
            }

            long keyTimeStamp = Long.parseLong(analyticsCache.getTimestamp());

            if(keyTimeStamp >= fromTs && keyTimeStamp <= toTs){
                sourceMap.put(analyticsCache.getEventType(), sourceMap.getOrDefault(analyticsCache.getEventType(), 0) + analyticsMetaData.getTotalNumber());
            }
        }

        return sourceMap;
    }
}
