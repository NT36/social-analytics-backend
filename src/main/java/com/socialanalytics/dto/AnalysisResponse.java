package com.socialanalytics.dto;

import com.socialanalytics.model.PlatformType;

import java.util.HashMap;
import java.util.Map;

public class AnalysisResponse {

    private PlatformType platform;

    private String period;

    private String startDate;

    private String endDate;

    private long totalEvents;

    private Map<String, Long> metrics =
            new HashMap<>();

    public AnalysisResponse() {
    }

    public PlatformType getPlatform() {
        return platform;
    }

    public void setPlatform(
            PlatformType platform
    ) {
        this.platform = platform;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(
            String period
    ) {
        this.period = period;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(
            String startDate
    ) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(
            String endDate
    ) {
        this.endDate = endDate;
    }

    public long getTotalEvents() {
        return totalEvents;
    }

    public void setTotalEvents(
            long totalEvents
    ) {
        this.totalEvents = totalEvents;
    }

    public Map<String, Long> getMetrics() {
        return metrics;
    }

    public void setMetrics(
            Map<String, Long> metrics
    ) {
        this.metrics = metrics;
    }

    public void addMetric(
            String key,
            long value
    ) {
        metrics.put(
                key,
                value
        );
    }
}
