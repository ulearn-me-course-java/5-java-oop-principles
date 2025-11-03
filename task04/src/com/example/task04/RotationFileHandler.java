package com.example.task04;

import java.nio.file.StandardOpenOption;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

public class RotationFileHandler implements MessageHandler {
    private final String basePath;
    private final ChronoUnit rotationUnit;
    private final DateTimeFormatter timeFormatter;

    public RotationFileHandler(String basePath, ChronoUnit rotationUnit) {
        this.basePath = basePath;
        this.rotationUnit = rotationUnit;
        this.timeFormatter = getDateTimeFormatter(rotationUnit);
    }

    private DateTimeFormatter getDateTimeFormatter(ChronoUnit rotationUnit) {
        switch (rotationUnit) {
            case HOURS: return DateTimeFormatter.ofPattern("yyyy-MM-dd-HH");
            case DAYS: return DateTimeFormatter.ofPattern("yyyy-MM-dd");
            case MONTHS: return DateTimeFormatter.ofPattern("yyyy-MM");
            default: return DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        }
    }

    private Path getCurrentFilePath() {
        LocalDateTime now = LocalDateTime.now().truncatedTo(rotationUnit);
        String filename = basePath + "_" + now.format(timeFormatter) + ".log";
        return Paths.get(filename);
    }

    @Override
    public void log(String message) {
        Path currentFilePath = getCurrentFilePath();

        try {
            if (currentFilePath.getParent() != null) {
                Files.createDirectories(currentFilePath.getParent());
            }
            Files.write(currentFilePath, (message + System.lineSeparator()).getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Cannot write to file: " + currentFilePath, e);
        }
    }
}
