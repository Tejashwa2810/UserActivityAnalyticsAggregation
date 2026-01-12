package com.example.UserActivityAnalyticsAggregation.dto;

import java.util.Map;

public class AnalyticsResponse {
    private Map<String, Integer> analysisMap;

    public AnalyticsResponse(Map<String, Integer> analysisMap) {
        this.analysisMap = analysisMap;
    }

    public Map<String, Integer> getAnalysisMap() {
        return analysisMap;
    }

    public void setAnalysisMap(Map<String, Integer> analysisMap) {
        this.analysisMap = analysisMap;
    }
}
