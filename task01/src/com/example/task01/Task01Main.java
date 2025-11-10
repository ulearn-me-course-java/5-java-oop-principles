package com.example.task01;

public class Task01Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getLogger("test");
        Logger logger2 = Logger.getLogger("test");

        System.out.println(logger1 == logger2);

        logger1.setLevel(Logger.Level.INFO);

        logger1.debug("Это сообщение не должно появиться"); // DEBUG < INFO
        logger1.info("Информационное сообщение");
        logger1.warning("Предупреждение!");
        logger1.error("Ошибка!");

        logger1.info("Пользователь %s вошел в систему", "Анна");
        logger1.warning("Осталось %d попыток", 3);

        Logger logger3 = Logger.getLogger("test2");
        logger3.setLevel(Logger.Level.DEBUG);
        logger3.debug("3 логгер");
    }
}