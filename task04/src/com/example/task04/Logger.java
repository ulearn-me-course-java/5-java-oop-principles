package com.example.task04;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Logger {
    private String name;
    private Level level;
    private List<MessageHandler> handlers = new ArrayList<>();

    public Logger(String name, Level level) {
        this.name = name;
        this.level = level;
    }

    public void addHandler(MessageHandler handler) {
        handlers.add(handler);
    }

    private String formatMessage(Level level, String message) {
        String date = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        return String.format("[%s] %s %s - %s", level.name(), date, name, message);
    }

    public void log(Level level, String message) {
        if (level.ordinal() >= this.level.ordinal()) {
            String formatted = formatMessage(level, message);
            for (MessageHandler h : handlers) {
                h.handle(formatted);
            }
        }
    }

    // Удобные методы для каждого уровня
    public void debug(String message) { log(Level.DEBUG, message); }
    public void info(String message) { log(Level.INFO, message); }
    public void warning(String message) { log(Level.WARNING, message); }
    public void error(String message) { log(Level.ERROR, message); }
}
