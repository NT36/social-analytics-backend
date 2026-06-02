package com.socialanalytics.service;

import com.socialanalytics.model.PeriodType;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DateRangeService {

    public LocalDate[] resolveRange(
            PeriodType period
    ) {

        LocalDate today =
                LocalDate.now();

        return switch (period) {

            case TODAY ->
                    new LocalDate[]{
                            today,
                            today
                    };

            case YESTERDAY ->
                    new LocalDate[]{
                            today.minusDays(1),
                            today.minusDays(1)
                    };

            case LAST_7_DAYS ->
                    new LocalDate[]{
                            today.minusDays(6),
                            today
                    };

            case LAST_30_DAYS ->
                    new LocalDate[]{
                            today.minusDays(29),
                            today
                    };

            case THIS_MONTH ->
                    new LocalDate[]{
                            today.withDayOfMonth(1),
                            today
                    };

            case THIS_YEAR ->
                    new LocalDate[]{
                            today.withDayOfYear(1),
                            today
                    };

            default ->
                    throw new RuntimeException(
                            "CUSTOM range requires dates"
                    );
        };
    }
}
