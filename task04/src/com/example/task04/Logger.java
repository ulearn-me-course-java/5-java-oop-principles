package com.example.task04;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Logger {
    // Константы для сравнения "Важности"
    public static final int DEBUG = 0;
    public static final int INFO = 1;
    public static final int WARNING = 2;
    public static final int ERROR = 3;

    private final String name;
    private int level = INFO;
    private static Map<String, Logger> storage = new HashMap<>(); // хранилище логгеров

    private List<MessageHandler> handlers = new ArrayList<>();

    private Logger(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public static Logger getLogger(String name){
        if (storage.containsKey(name)){
            return storage.get(name);
        }
        else{
            Logger logger = new Logger(name);
            storage.put(name, logger);
            return logger;
        }
    }

    public void setLevel(int newLevel){
        if(newLevel >= DEBUG && newLevel <= ERROR){
            this.level = newLevel;
        }
    }

    public int getLevel(){
        return this.level;
    }

    // Преобразование числового уровня в текстовый
    private String getLevelName(int level) {
        switch (level) {
            case DEBUG: return "DEBUG";
            case INFO: return "INFO";
            case WARNING: return "WARNING";
            case ERROR: return "ERROR";
            default: return "UNKNOWN";
        }
    }

    // Форматирование полного сообщения согласно заданию
    private String formatLogMessage(int level, String message) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        String levelName = getLevelName(level);

        return String.format("[%s] %s %s %s - %s", levelName, date, time, this.name, message);
    }

    // Публичные методы log
    public void log(int level, String message) {
        if (level >= this.level) {
            String formattedMessage = formatLogMessage(level, message);

            for (MessageHandler handler : handlers){
                handler.handle(formattedMessage);
            }
        }
    }

    public void log(int level, String template, Object... args) {
        if (level >= this.level) {
            String formattedMessage = formatMessage(template, args);
            log(level, formattedMessage);
        }
    }

    // Вспомогательный метод для форматирования
    private String formatMessage(String template, Object... args) {
        String result = template;
        for (Object arg : args) {
            result = result.replaceFirst("\\{\\}", String.valueOf(arg));
        }
        return result;
    }

    // Простые методы для уровней
    public void debug(String message) {
        log(DEBUG, message);
    }

    public void info(String message) {
        log(INFO, message);
    }

    public void warning(String message) {
        log(WARNING, message);
    }

    public void error(String message) {
        log(ERROR, message);
    }

    // Методы с шаблонами для уровней
    public void debug(String template, Object... args) {
        log(DEBUG, template, args);
    }

    public void info(String template, Object... args) {
        log(INFO, template, args);
    }

    public void warning(String template, Object... args) {
        log(WARNING, template, args);
    }

    public void error(String template, Object... args) {
        log(ERROR, template, args);
    }

    public void addHandler(MessageHandler handler){
        handlers.add(handler);
    }

}
