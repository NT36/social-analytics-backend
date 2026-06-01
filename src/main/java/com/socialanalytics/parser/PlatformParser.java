package com.socialanalytics.parser;

import com.socialanalytics.model.ActivityEvent;

import java.nio.file.Path;
import java.util.List;

public interface PlatformParser {

    List<ActivityEvent> parse(
            Path extractedDirectory
    ) throws Exception;
}
