package com.example.UserActivityAnalyticsAggregation.cache;


public final class AnalyticsCache {

    private final String eventType;
    private final String timestamp;

    public AnalyticsCache(String eventType, String timestamp) {
        this.eventType = eventType;
        this.timestamp = timestamp;
    }

    public String getEventType() {
        return eventType;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AnalyticsCache)) return false;
        AnalyticsCache that = (AnalyticsCache) o;
        return eventType.equals(that.eventType)
                && timestamp.equals(that.timestamp);
    }

    @Override
    public int hashCode() {
        return 31 * eventType.hashCode() + timestamp.hashCode();
    }
}

