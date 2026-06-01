package com.socialanalytics.parser;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.socialanalytics.model.ActivityEvent;
import com.socialanalytics.model.PlatformType;

import org.springframework.stereotype.Component;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Component
public class InstagramParser
        implements PlatformParser {

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    @Override
    public List<ActivityEvent> parse(
            Path extractedDirectory
    ) throws Exception {

        List<ActivityEvent> events =
                new ArrayList<>();

        try (
                Stream<Path> paths =
                        Files.walk(
                                extractedDirectory
                        )
        ) {

            paths.filter(
                            Files::isRegularFile
                    )

                    .filter(path ->
                            path.toString()
                                    .endsWith(".json")
                    )

                    .forEach(path -> {

                        String lower =
                                path.toString()
                                        .toLowerCase();

                        try {

                            if (
                                    lower.contains("post")
                            ) {

                                parsePosts(
                                        path,
                                        events
                                );
                            }

                            if (
                                    lower.contains(
                                            "comment"
                                    )
                            ) {

                                parseComments(
                                        path,
                                        events
                                );
                            }

                            if (
                                    lower.contains(
                                            "like"
                                    )
                            ) {

                                parseLikes(
                                        path,
                                        events
                                );
                            }

                        } catch (
                                Exception e
                        ) {

                            System.out.println(
                                    "Skipped: "
                                            + path
                            );
                        }

                    });
        }

        return events;
    }

    private void parsePosts(
            Path file,
            List<ActivityEvent> events
    ) throws IOException {

        JsonNode root =
                objectMapper.readTree(
                        file.toFile()
                );

        extractTimestamps(
                root,
                "POST",
                events
        );
    }

    private void parseComments(
            Path file,
            List<ActivityEvent> events
    ) throws IOException {

        JsonNode root =
                objectMapper.readTree(
                        file.toFile()
                );

        extractTimestamps(
                root,
                "COMMENT",
                events
        );
    }

    private void parseLikes(
            Path file,
            List<ActivityEvent> events
    ) throws IOException {

        JsonNode root =
                objectMapper.readTree(
                        file.toFile()
                );

        extractTimestamps(
                root,
                "LIKE",
                events
        );
    }

    private void extractTimestamps(
            JsonNode node,
            String type,
            List<ActivityEvent> events
    ) {

        if (node.isArray()) {

            for (
                    JsonNode child : node
            ) {

                extractTimestamps(
                        child,
                        type,
                        events
                );
            }
        }

        if (node.isObject()) {

            if (
                    node.has("timestamp")
            ) {

                long timestamp =
                        node.get(
                                "timestamp"
                        ).asLong();

                LocalDateTime dateTime =
                        Instant.ofEpochSecond(
                                        timestamp
                                )
                                .atZone(
                                        ZoneId
                                                .systemDefault()
                                )
                                .toLocalDateTime();

                events.add(
                        new ActivityEvent(
                                PlatformType
                                        .INSTAGRAM,
                                type,
                                dateTime
                        )
                );
            }

            node.fields()
                    .forEachRemaining(
                            entry ->
                                    extractTimestamps(
                                            entry
                                                    .getValue(),
                                            type,
                                            events
                                    )
                    );
        }
    }
}
