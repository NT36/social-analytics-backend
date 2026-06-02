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

                                path.contains("your_instagram_activity")

                                ||

                                path.contains("tweets.js")

                                ||

                                path.contains("twitter")

                                ||

                                path.contains("your_facebook_activity")

                                ||

                                path.contains("facebook")

                                ||

                                path.contains("takeout")

                                ||

                                path.contains("youtube")
                )

                .findFirst()

                .map(path -> {

                    if (

                            path.contains(
                                    "your_instagram_activity"
                            )

                                    ||

                                    path.contains(
                                            "instagram"
                                    )

                    ) {

                        return PlatformType.INSTAGRAM;
                    }

                    if (

                            path.contains(
                                    "tweets.js"
                            )

                                    ||

                                    path.contains(
                                            "twitter"
                                    )

                    ) {

                        return PlatformType.TWITTER;
                    }

                    if (

                            path.contains(
                                    "your_facebook_activity"
                            )

                                    ||

                                    path.contains(
                                            "facebook"
                                    )

                    ) {

                        return PlatformType.FACEBOOK;
                    }

                    if (

                            path.contains(
                                    "takeout"
                            )

                                    ||

                                    path.contains(
                                            "youtube"
                                    )

                    ) {

                        return PlatformType.YOUTUBE;
                    }

                    return PlatformType.UNKNOWN;

                })

                .orElse(
                        PlatformType.UNKNOWN
                );
    }
}
