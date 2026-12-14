package com.example.task04;

import java.time.temporal.ChronoUnit;

/**
 * Демонстрационный класс для проверки работы продвинутого логгера и его обработчиков.
 */
public class Task04Main {

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        Logger logger = Logger.getLogger("app");
        logger.setLevel(Logger.Level.INFO);

        ConsoleHandler consoleHandler = new ConsoleHandler();
        FileHandler fileHandler = new FileHandler("logs/application.log");
        RotationFileHandler rotationHandler = new RotationFileHandler("logs/hourly.log", ChronoUnit.HOURS);
        MemoryHandler memoryHandler = new MemoryHandler(consoleHandler, 3);

        logger.addHandler(fileHandler);
        logger.addHandler(rotationHandler);
        logger.addHandler(memoryHandler);

        logger.debug("Отладочное сообщение — будет проигнорировано");
        logger.info("Сообщение 1 (в буфере памяти)");
        logger.warning("Сообщение 2 (в буфере памяти)");
        logger.error("Сообщение 3 — заполнит буфер (3/3) и вызовет сброс в консоль");

        logger.info("Сообщение 4 (останется в буфере до вызова flush)");
        memoryHandler.flush();
    }
}