package com.socialanalytics.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class ZipExtractionService {

    public Path extractZip(
            MultipartFile file
    ) throws IOException {

        Path tempDir =
                Files.createTempDirectory(
                        "social-analytics-"
                );

        try (
                InputStream inputStream =
                        file.getInputStream();

                ZipInputStream zipInputStream =
                        new ZipInputStream(
                                inputStream
                        )
        ) {

            ZipEntry entry;

            while (
                    (entry =
                             zipInputStream.getNextEntry())
                            != null
            ) {

                Path target =
                        tempDir.resolve(
                                entry.getName()
                        );

                if (entry.isDirectory()) {

                    Files.createDirectories(
                            target
                    );

                } else {

                    Files.createDirectories(
                            target.getParent()
                    );

                    Files.copy(
                            zipInputStream,
                            target,
                            StandardCopyOption.REPLACE_EXISTING
                    );
                }

                zipInputStream.closeEntry();
            }
        }

        return tempDir;
    }
}
