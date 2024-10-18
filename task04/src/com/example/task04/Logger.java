package com.example.task04;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class Logger {
    private static final ConcurrentHashMap<String, Logger> LOGGERS = new ConcurrentHashMap<>();
    private static final LogLevel DEFAULT_LOG_LEVEL = LogLevel.DEBUG;

    private final String name;
    private LogLevel logLevel;
    private final ArrayList<MessageHandler> handlers = new ArrayList<>();

    public Logger(String name) {
        this(name, DEFAULT_LOG_LEVEL);
    }

    public Logger(String name, LogLevel logLevel) {
        this.name = name;
        this.logLevel = logLevel;
    }

    public static Logger getLogger(String name) {
        Logger logger = LOGGERS.getOrDefault(name, null);

        if(logger == null) {
            logger = new Logger(name);
            LOGGERS.put(name, logger);
        }

        return logger;
    }

    public void debug(String message) {
        log(LogLevel.DEBUG, message);
    }

    public void debug(String message, Object... args) {
        log(LogLevel.DEBUG, message, args);
    }

    public void info(String message) {
        log(LogLevel.INFO, message);
    }

    public void info(String message, Object... args) {
        log(LogLevel.INFO, message, args);
    }

    public void warning(String message) {
        log(LogLevel.WARNING, message);
    }

    public void warning(String message, Object... args) {
        log(LogLevel.WARNING, message, args);
    }

    public void error(String message) {
        log(LogLevel.ERROR, message);
    }

    public void error(String message, Object... args) {
        log(LogLevel.ERROR, message, args);
    }

    public void log(LogLevel logLevel, String message) {
        log(logLevel, message, new Object[0]);
    }

    public void log(LogLevel logLevel, String template, Object... args) {
        if(logLevel.ordinal() < this.logLevel.ordinal())
            return;

        String message = constructMessage(logLevel, template, args);

        for (MessageHandler handler : handlers) {
            handler.handle(message);
        }
    }

    public void addHandler(MessageHandler handler) {
        handlers.add(handler);
    }

    private String constructMessage(LogLevel logLevel, String template,Object... args) {
        String formattedTemplate = String.format(template, args);

        String dateTimePart = formatDateNow("yyyy.MM.dd HH:mm:ss");
        String message = String.format("[%s] %s %s - %s", logLevel, dateTimePart, this.name, formattedTemplate);

        return message;
    }

    private String formatDateNow(String pattern) {
        LocalDateTime now = LocalDateTime.now();
        return formatDate(now, pattern);
    }

    private String formatDate(LocalDateTime date, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return formatter.format(date);
    }

    public LogLevel getLevel() {
        return logLevel;
    }

    public void setLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    public String getName() {
        return this.name;
    }
}
