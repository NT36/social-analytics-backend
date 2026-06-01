package com.socialanalytics.service;

import com.socialanalytics.model.PlatformType;

import com.socialanalytics.parser.FacebookParser;
import com.socialanalytics.parser.InstagramParser;
import com.socialanalytics.parser.PlatformParser;
import com.socialanalytics.parser.TwitterParser;
import com.socialanalytics.parser.YoutubeParser;

import org.springframework.stereotype.Service;

@Service
public class ParserRegistryService {

    private final InstagramParser instagramParser;

    private final TwitterParser twitterParser;

    private final FacebookParser facebookParser;

    private final YoutubeParser youtubeParser;

    public ParserRegistryService(

            InstagramParser instagramParser,

            TwitterParser twitterParser,

            FacebookParser facebookParser,

            YoutubeParser youtubeParser

    ) {

        this.instagramParser =
                instagramParser;

        this.twitterParser =
                twitterParser;

        this.facebookParser =
                facebookParser;

        this.youtubeParser =
                youtubeParser;
    }

    public PlatformParser getParser(
            PlatformType platform
    ) {

        return switch (platform) {

            case INSTAGRAM ->
                    instagramParser;

            case TWITTER ->
                    twitterParser;

            case FACEBOOK ->
                    facebookParser;

            case YOUTUBE ->
                    youtubeParser;

            default ->
                    throw new RuntimeException(
                            "Unsupported platform: "
                                    + platform
                    );
        };
    }
}
