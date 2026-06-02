package com.socialanalytics.service;

import com.socialanalytics.dto.AnalysisResponse;

import com.socialanalytics.model.ActivityEvent;
import com.socialanalytics.model.PlatformType;

import com.socialanalytics.parser.PlatformParser;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;

import java.time.LocalDate;

import java.util.List;

@Service
public class AnalysisService {

    private final ZipExtractionService zipExtractionService;

    private final PlatformDetectionService platformDetectionService;

    private final ParserRegistryService parserRegistryService;

    private final DateRangeFilterService dateRangeFilterService;

    public AnalysisService(

            ZipExtractionService zipExtractionService,

            PlatformDetectionService platformDetectionService,

            ParserRegistryService parserRegistryService,

            DateRangeFilterService dateRangeFilterService

    ) {

        this.zipExtractionService =
                zipExtractionService;

        this.platformDetectionService =
                platformDetectionService;

        this.parserRegistryService =
                parserRegistryService;

        this.dateRangeFilterService =
                dateRangeFilterService;
    }

    public AnalysisResponse analyze(

            MultipartFile file,

            LocalDate startDate,

            LocalDate endDate,

            String period

    ) throws Exception {

        Path extractedDirectory =
                zipExtractionService
                        .extractZip(file);

        PlatformType platform =
                platformDetectionService
                        .detect(
                                extractedDirectory
                        );

        PlatformParser parser =
                parserRegistryService
                        .getParser(platform);

        List<ActivityEvent> events =
                parser.parse(
                        extractedDirectory
                );

        events =
                dateRangeFilterService
                        .filterEvents(
                                events,
                                startDate,
                                endDate
                        );

        long posts =
                events.stream()
                        .filter(e ->
                                e.getActivityType()
                                        .equals("POST"))
                        .count();

        long comments =
                events.stream()
                        .filter(e ->
                                e.getActivityType()
                                        .equals("COMMENT"))
                        .count();

        long likes =
                events.stream()
                        .filter(e ->
                                e.getActivityType()
                                        .equals("LIKE"))
                        .count();

        long replies =
                events.stream()
                        .filter(e ->
                                e.getActivityType()
                                        .equals("REPLY"))
                        .count();

        long videos =
                events.stream()
                        .filter(e ->
                                e.getActivityType()
                                        .equals("VIDEO"))
                        .count();

        AnalysisResponse response =
                new AnalysisResponse();

        response.setPlatform(
                platform
        );

        response.setPeriod(
                period
        );

        response.setStartDate(
                startDate.toString()
        );

        response.setEndDate(
                endDate.toString()
        );

        response.setTotalEvents(
                events.size()
        );

        response.addMetric(
                "posts",
                posts
        );

        response.addMetric(
                "comments",
                comments
        );

        response.addMetric(
                "likes",
                likes
        );

        response.addMetric(
                "replies",
                replies
        );

        response.addMetric(
                "videos",
                videos
        );

        return response;
    }
}
