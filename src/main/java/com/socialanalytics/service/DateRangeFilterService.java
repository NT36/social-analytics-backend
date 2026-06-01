package com.socialanalytics.service;

import com.socialanalytics.model.ActivityEvent;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DateRangeFilterService {

    public List<ActivityEvent> filterEvents(
            List<ActivityEvent> events,
            LocalDate startDate,
            LocalDate endDate
    ) {

        return events.stream()

                .filter(event -> {

                    LocalDate eventDate =
                            event.getTimestamp()
                                    .toLocalDate();

                    return !eventDate.isBefore(startDate)
                            &&
                            !eventDate.isAfter(endDate);

                })

                .toList();
    }
}
