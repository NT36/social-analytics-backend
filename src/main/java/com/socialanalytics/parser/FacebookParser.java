package com.socialanalytics.parser;

import com.socialanalytics.model.ActivityEvent;

import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Component
public class FacebookParser
        implements PlatformParser {

    @Override
    public List<ActivityEvent> parse(
            Path extractedDirectory
    ) {

        return new ArrayList<>();
    }
}
