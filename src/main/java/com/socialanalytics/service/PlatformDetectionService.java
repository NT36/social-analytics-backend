package com.socialanalytics.service;

import com.socialanalytics.model.PlatformType;

import org.springframework.stereotype.Service;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class PlatformDetectionService {

    public PlatformType detect(
            Path extractedDirectory
    ) throws IOException {

        return Files.walk(extractedDirectory)
                .map(Path::toString)
                .map(String::toLowerCase)

                .filter(path ->
                        path.contains("instagram")
                                ||
                                path.contains("twitter")
                                ||
                                path.contains("facebook")
                                ||
                                path.contains("youtube")
                                ||
                                path.contains("tweets.js")
                )

                .findFirst()

                .map(path -> {

                    if (path.contains("instagram"))
                        return PlatformType.INSTAGRAM;

                    if (path.contains("tweets.js"))
                        return PlatformType.TWITTER;

                    if (path.contains("twitter"))
                        return PlatformType.TWITTER;

                    if (path.contains("facebook"))
                        return PlatformType.FACEBOOK;

                    if (path.contains("youtube"))
                        return PlatformType.YOUTUBE;

                    return PlatformType.UNKNOWN;

                })

                .orElse(
                        PlatformType.UNKNOWN
                );
    }
}
