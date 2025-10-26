package com.example.task04;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Task04Main {
    public static void main(String[] args) {
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.log("Hi!");

        FileHandler fileHandler = new FileHandler();
        fileHandler.log("I will write this to a file");

        RotationFileHandler rotationFileHandler = new RotationFileHandler(ChronoUnit.DAYS);
        rotationFileHandler.log("And this today");

        ArrayList<MessageHandler> handlers = new ArrayList<>();
        handlers.add(consoleHandler);
        handlers.add(fileHandler);

        MemoryHandler memoryHandler = new MemoryHandler(2, handlers);
        memoryHandler.log("This message will be displayed someday");
        memoryHandler.log("...");
    }
}
