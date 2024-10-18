package com.example.task01;

public class Task01Main {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger("Main");
        logger.log(LogLevel.INFO, "I hate Java");

        Logger logger2 = Logger.getLogger("Main");
        logger.log(LogLevel.INFO, "Are loggers equal? %b", logger == logger2);

        logger.setLevel(LogLevel.WARNING);
        logger.info("This message should not be printed");
        logger.error("But this one should");
    }
}
