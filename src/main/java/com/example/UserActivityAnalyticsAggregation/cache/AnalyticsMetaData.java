package com.example.UserActivityAnalyticsAggregation.cache;

import java.util.concurrent.atomic.LongAdder;

public class AnalyticsMetaData {

    private final LongAdder counter;
    private final long expiresAt;

    public AnalyticsMetaData(long expiresAt) {
        this.counter = new LongAdder();
        this.expiresAt = expiresAt;
    }

    public void increment() {
        counter.increment();
    }

    public int getTotalNumber() {
        return counter.intValue();
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiresAt;
    }
}

