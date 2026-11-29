package com.example.task01;

public class Task01Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getLogger("test");
        Logger logger2 = Logger.getLogger("test");
        System.out.println("Один и тот же объект: " + (logger1 == logger2)); // true

        logger1.setLevel(Logger.Level.WARNING);
        logger1.debug("Не выведется");
        logger1.info("Тоже не выведется");
        logger1.warning("Предупреждение: код %d", 404);
        logger1.error("Критическая ошибка");
    }
}