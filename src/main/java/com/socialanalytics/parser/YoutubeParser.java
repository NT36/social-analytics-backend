package com.socialanalytics.parser;

import com.socialanalytics.model.ActivityEvent;
import com.socialanalytics.model.PlatformType;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;

import java.nio.file.Files;
import java.nio.file.Path;

import java.time.OffsetDateTime;
import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Component
public class YoutubeParser
        implements PlatformParser {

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

                    .forEach(path -> {

                        String file =
                                path.toString()
                                        .toLowerCase();

                        try {

                            if (
                                    file.endsWith(
                                            "comments.csv"
                                    )
                            ) {

                                parseCsvFile(

                                        path,

                                        "COMMENT",

                                        events
                                );
                            }

                            if (
                                    file.endsWith(
                                            "posts.csv"
                                    )
                            ) {

                                parseCsvFile(

                                        path,

                                        "POST",

                                        events
                                );
                            }

                            if (
                                    file.endsWith(
                                            "subscriptions.csv"
                                    )
                            ) {

                                parseCsvFile(

                                        path,

                                        "SUBSCRIPTION",

                                        events
                                );
                            }

                            if (
                                    file.endsWith(
                                            "videos.csv"
                                    )
                            ) {

                                parseCsvFile(

                                        path,

                                        "VIDEO",

                                        events
                                );
                            }

                            if (
                                    file.endsWith(
                                            "video recordings.csv"
                                    )
                            ) {

                                parseCsvFile(

                                        path,

                                        "VIDEO",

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

                            e.printStackTrace();
                        }

                    });

        }

        return events;
    }

    private void parseCsvFile(

            Path file,

            String activityType,

            List<ActivityEvent> events

    ) throws Exception {

        try (
                BufferedReader reader =
                        Files.newBufferedReader(
                                file
                        )
        ) {

            String header =
                    reader.readLine();

            if (
                    header == null
            ) {
                return;
            }

            String[] columns =
                    header.split(",");

            int timestampIndex =
                    findTimestampColumn(
                            columns
                    );

            if (
                    timestampIndex == -1
            ) {

                System.out.println(
                        "No timestamp column found in: "
                                + file
                );

                return;
            }

            String line;

            while (
                    (line =
                             reader.readLine())
                            != null
            ) {

                try {

                    String[] values =
                            line.split(
                                    ",(?=([^\"]*\"[^\"]*\")*[^\"]*$)"
                            );

                    if (
                            values.length
                                    <= timestampIndex
                    ) {
                        continue;
                    }

                    String timestampString =
                            values[
                                    timestampIndex
                                    ]
                                    .replace(
                                            "\"",
                                            ""
                                    )
                                    .trim();

                    if (
                            timestampString.isBlank()
                    ) {
                        continue;
                    }

                    LocalDateTime timestamp =
                            OffsetDateTime
                                    .parse(
                                            timestampString
                                    )
                                    .toLocalDateTime();

                    events.add(

                            new ActivityEvent(

                                    PlatformType.YOUTUBE,

                                    activityType,

                                    timestamp
                            )
                    );

                } catch (
                        Exception ignored
                ) {
                }
            }
        }
    }

    private int findTimestampColumn(
            String[] columns
    ) {

        for (
                int i = 0;
                i < columns.length;
                i++
        ) {

            String column =
                    columns[i]
                            .toLowerCase();

            if (
                    column.contains(
                            "timestamp"
                    )
            ) {

                return i;
            }

            if (
                    column.contains(
                            "creation time"
                    )
            ) {

                return i;
            }

            if (
                    column.contains(
                            "create time"
                    )
            ) {

                return i;
            }

            if (
                    column.contains(
                            "publish time"
                    )
            ) {

                return i;
            }

            if (
                    column.contains(
                            "publish timestamp"
                    )
            ) {

                return i;
            }
        }

        return -1;
    }
}
