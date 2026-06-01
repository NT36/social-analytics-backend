package com.socialanalytics.model;

import java.time.LocalDateTime;

public class ActivityEvent {

    private PlatformType platform;

    private String activityType;

    private LocalDateTime timestamp;

    public ActivityEvent() {
    }

    public ActivityEvent(
            PlatformType platform,
            String activityType,
            LocalDateTime timestamp
    ) {
        this.platform = platform;
        this.activityType = activityType;
        this.timestamp = timestamp;
    }

    public PlatformType getPlatform() {
        return platform;
    }

    public void setPlatform(
            PlatformType platform
    ) {
        this.platform = platform;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(
            String activityType
    ) {
        this.activityType = activityType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(
            LocalDateTime timestamp
    ) {
        this.timestamp = timestamp;
    }
}
