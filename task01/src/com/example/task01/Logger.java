package com.example.task01;

import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Logger {
    public enum Level {
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }

    private static final ArrayList<Logger> loggers = new ArrayList<>();

    private final String name;
    private Level currentLevel = Level.DEBUG;

    private Logger(String name) {
        this.name = name;
    }

    public static Logger getLogger(String name) {
        for (Logger logger : loggers) {
            if (logger.name.equals(name)) {
                return logger;
            }
        }

        Logger newLogger = new Logger(name);
        loggers.add(newLogger);
        return newLogger;
    }

    public String getName() {
        return name;
    }

    public void setLevel(Level level) {
        this.currentLevel = level;
    }

    public Level getLevel() {
        return currentLevel;
    }

    private String getCurrentDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd");
        return dateFormat.format(new Date());
    }

    private String getCurrentTime() {
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        return timeFormat.format(new Date());
    }

    private void logMessage(Level level, String message) {
        if (level.ordinal() < currentLevel.ordinal()) {
            return;
        }

        String date = getCurrentDate();
        String time = getCurrentTime();

        String formattedMessage = String.format("[%s] %s %s %s - %s",
                level, date, time, name, message);

        System.out.println(formattedMessage);
    }

    public void debug(String message) {
        logMessage(Level.DEBUG, message);
    }

    public void debug(String template, Object... args) {
        String message = MessageFormat.format(template, args);
        logMessage(Level.DEBUG, message);
    }

    public void info(String message) {
        logMessage(Level.INFO, message);
    }

    public void info(String template, Object... args) {
        String message = MessageFormat.format(template, args);
        logMessage(Level.INFO, message);
    }

    public void warning(String message) {
        logMessage(Level.WARNING, message);
    }

    public void warning(String template, Object... args) {
        String message = MessageFormat.format(template, args);
        logMessage(Level.WARNING, message);
    }

    public void error(String message) {
        logMessage(Level.ERROR, message);
    }

    public void error(String template, Object... args) {
        String message = MessageFormat.format(template, args);
        logMessage(Level.ERROR, message);
    }

    public void log(Level level, String message) {
        logMessage(level, message);
    }

    public void log(Level level, String template, Object... args) {
        String message = MessageFormat.format(template, args);
        logMessage(level, message);
    }
}