package com.example.task04;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class RotationFileHandler implements MessageHandler {
    private String fileName;
    private String currentFile;

    public RotationFileHandler(String fileName) {
        this.fileName = fileName;
        this.currentFile = getCurrentFileName();
    }

    private String getCurrentFileName() {
        String hour = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH"));
        return fileName.replace(".", "_" + hour + ".");
    }

    public void handle(String message) {
        String newFile = getCurrentFileName();
        if (!newFile.equals(currentFile)) {
            currentFile = newFile; // сменили файл при смене часа
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(currentFile, true))) {
            writer.println(message);
        } catch (IOException e) {
            // игнорируем ошибки
        }
    }
}
