package com.socialanalytics.controller;

import com.socialanalytics.dto.AnalysisResponse;

import com.socialanalytics.model.PeriodType;

import com.socialanalytics.service.AnalysisService;
import com.socialanalytics.service.DateRangeService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class AnalysisController {

    private final AnalysisService
            analysisService;

    private final DateRangeService
            dateRangeService;

    public AnalysisController(

            AnalysisService analysisService,

            DateRangeService dateRangeService

    ) {

        this.analysisService =
                analysisService;

        this.dateRangeService =
                dateRangeService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponse>
    analyze(

            @RequestParam("file")
            MultipartFile file,

            @RequestParam(required = false)
            String startDate,

            @RequestParam(required = false)
            String endDate,

            @RequestParam(required = false)
            String period

    ) throws Exception {

        LocalDate start;
        LocalDate end;
        String actualPeriod;

        if (
                period != null
        ) {

            LocalDate[] range =
                    dateRangeService
                            .resolveRange(

                                    PeriodType.valueOf(
                                            period
                                    )
                            );

            start =
                    range[0];

            end =
                    range[1];

            actualPeriod =
                    period;

        } else {

            start =
                    LocalDate.parse(
                            startDate
                    );

            end =
                    LocalDate.parse(
                            endDate
                    );

            actualPeriod =
                    "CUSTOM";
        }

        return ResponseEntity.ok(

                analysisService.analyze(

                        file,

                        start,

                        end,

                        actualPeriod
                )
        );
    }
}
