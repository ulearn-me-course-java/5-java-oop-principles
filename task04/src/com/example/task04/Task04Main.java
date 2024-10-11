package com.example.task04;

public class Task04Main {
    public static void main(String[] args)
    {
        Logger logger = new Logger();

        logger.registerLogger(new ConsoleHandler());
        logger.registerLogger(new FileHandler("logFile"));
        logger.registerLogger(new RotationFileHandler());
        logger.registerLogger(new MemoryHandler(new ConsoleHandler()));

        logger.log(Level.DEBUG, "meme");
        logger.log(Level.DEBUG, "pepe");
    }
}