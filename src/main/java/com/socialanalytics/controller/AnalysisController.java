package com.socialanalytics.controller;

import com.socialanalytics.dto.AnalysisResponse;
import com.socialanalytics.service.AnalysisService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class AnalysisController {

    private final AnalysisService
            analysisService;

    public AnalysisController(
            AnalysisService analysisService
    ) {

        this.analysisService =
                analysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponse>
    analyze(

            @RequestParam("file")
            MultipartFile file,

            @RequestParam
            String startDate,

            @RequestParam
            String endDate

    ) throws Exception {

        return ResponseEntity.ok(

                analysisService.analyze(

                        file,

                        LocalDate.parse(
                                startDate
                        ),

                        LocalDate.parse(
                                endDate
                        )
                )
        );
    }
}
