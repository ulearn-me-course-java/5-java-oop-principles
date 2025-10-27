package com.example.task04;

import java.io.FileWriter;
import java.io.IOException;

public class FileHandler implements MessageHandler {
    private String fileName;

    public FileHandler(String fileName) {
        this.fileName = fileName;
    }

    public void handle(String message) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(message + "\n"); // добавляем перенос строки
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
