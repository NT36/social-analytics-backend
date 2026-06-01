package com.socialanalytics.dto;

import com.socialanalytics.model.PlatformType;

import java.util.HashMap;
import java.util.Map;

public class AnalysisResponse {

    private PlatformType platform;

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

    public Map<String, Long> getMetrics() {
        return metrics;
    }

    public void setMetrics(
            Map<String, Long> metrics
    ) {
        this.metrics = metrics;
    }

    public void addMetric(
            String name,
            long value
    ) {
        metrics.put(name, value);
    }
}
