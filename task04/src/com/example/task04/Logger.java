package com.example.task04;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Logger {

    public enum Level {
        DEBUG, INFO, WARNING, ERROR
    }

    private String name;
    private Level currentLevel = Level.DEBUG;
    private static List<Logger> loggers = new ArrayList<>();
    private List<MessageHandler> handlers = new ArrayList<>(); // Список обработчиков


    public Logger(String name) {
        this.name = name;
    }


    public static Logger getLogger(String name) {
        for (Logger logger : loggers) {
            if (logger.getName().equals(name)) {
                return logger;
            }
        }
        Logger logger = new Logger(name);
        loggers.add(logger);
        return logger;
    }

    public String getName() {
        return name;
    }

    public void setLevel(Level level) {
        this.currentLevel = level;
    }

    public Level getLevel() {
        return this.currentLevel;
    }


    public void addHandler(MessageHandler handler) {
        handlers.add(handler); // Добавить обработчик
    }

    public void removeHandler(MessageHandler handler) {
        handlers.remove(handler); // Удалить обработчик
    }


    private void log(Level level, String message) {
        if (level.ordinal() >= currentLevel.ordinal()) {
            String timestamp = getCurrentTimestamp();
            String formattedMessage = "[" + level + "] " + timestamp + " " + name + " - " + message;

            for (MessageHandler handler : handlers) {
                handler.log(formattedMessage);
            }
        }
    }

    private void log(Level level, String format, Object... args) {
        if (level.ordinal() >= currentLevel.ordinal()) {
            String message = String.format(format, args);
            log(level, message);
        }
    }

    public void debug(String message) {
        log(Level.DEBUG, message);
    }

    public void debug(String format, Object... args) {
        log(Level.DEBUG, format, args);
    }

    public void info(String message) {
        log(Level.INFO, message);
    }

    public void info(String format, Object... args) {
        log(Level.INFO, format, args);
    }

    public void warning(String message) {
        log(Level.WARNING, message);
    }

    public void warning(String format, Object... args) {
        log(Level.WARNING, format, args);
    }

    public void error(String message) {
        log(Level.ERROR, message);
    }

    public void error(String format, Object... args) {
        log(Level.ERROR, format, args);
    }

    private String getCurrentTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
        return sdf.format(new Date());
    }
}
