package com.example.task04;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.StandardOpenOption;

public class FileHandler implements MessageHandler {
    private final Path filePath;

    public FileHandler(String filePath) {
        this.filePath = Paths.get(filePath);
        try {
            if (this.filePath.getParent() != null) {
                Files.createDirectories(this.filePath.getParent());
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot create directories", e);
        }
    }

    @Override
    public void log(String message) {
        try {
            Files.write(filePath, (message + System.lineSeparator()).getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Cannot write to file: " + filePath, e);
        }
    }
}
