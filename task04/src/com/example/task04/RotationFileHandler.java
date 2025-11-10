package com.example.task04;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RotationFileHandler implements MessageHandler {
    private MessageHandler currentFileHandler;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH");
    private String lastFileName = "";

    @Override
    public void handle(String message) {
        String currentFile = "log_" + LocalDateTime.now().format(formatter) + ".txt";
        if (!currentFile.equals(lastFileName)) {
            lastFileName = currentFile;
            currentFileHandler = new FileHandler(currentFile);
        }
        currentFileHandler.handle(message);
    }
}
