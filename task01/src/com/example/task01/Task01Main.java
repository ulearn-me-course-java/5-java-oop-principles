package com.example.task01;

public class Task01Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getLogger("test");
        Logger logger2 = Logger.getLogger("test");
        System.out.println("Один и тот же экземпляр: " + (logger1 == logger2));

        Logger logger = Logger.getLogger("myApp");

        logger.setLevel(Logger.Level.INFO);

        logger.debug("Это отладочное сообщение");
        logger.debug("Пользователь {0} вошел в систему", "admin");

        logger.info("Приложение запущено");
        logger.info("Обработано {0} запросов за {1} секунд", 150, 5);

        logger.warning("Загрузка процессора превышает 80%");

        logger.error("Не удалось подключиться к базе данных");
        logger.log(Logger.Level.ERROR, "Критическая ошибка: {0}", "OutOfMemory");

        logger.setLevel(Logger.Level.DEBUG);
        logger.debug("Теперь отладочные сообщения видны");

        Logger anotherLogger = Logger.getLogger("anotherApp");
        anotherLogger.setLevel(Logger.Level.WARNING);
        anotherLogger.info("Это сообщение не будет выведено");
        anotherLogger.warning("А это предупреждение будет");
    }
}