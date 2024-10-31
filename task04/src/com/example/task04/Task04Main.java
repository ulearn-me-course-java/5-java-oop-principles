package com.example.task04;

public class Task04Main {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger("MyLogger");

        // Создайте обработчики
        MessageHandler fileHandler = new FileHandler("log.txt");
        MessageHandler memoryHandler = new MemoryHandler(fileHandler);
        MessageHandler consoleHandler = new ConsoleHandler();
        MessageHandler rotationHandler = new RotationFileHandler();

        // Добавьте обработчики в логгер
        logger.addHandler(fileHandler);
        logger.addHandler(rotationHandler);
        logger.addHandler(memoryHandler);
        logger.addHandler(consoleHandler);

        // Логирование
        logger.info("ABC!@#INFO");
        logger.error("ABC123ERROR");
    }
}
