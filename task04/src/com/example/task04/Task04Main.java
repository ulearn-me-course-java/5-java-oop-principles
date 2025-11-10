package com.example.task04;

public class Task04Main {
    public static void main(String[] args) {
        Logger logger = new Logger("MyLogger", Level.DEBUG);

        logger.addHandler(new ConsoleHandler());
        logger.addHandler(new FileHandler("all_logs.txt"));
        logger.addHandler(new RotationFileHandler());
        logger.addHandler(new MemoryHandler());

        logger.debug("Debug message");
        logger.info("Info message");
        logger.warning("Warning message");
        logger.error("Error message");
    }
}
