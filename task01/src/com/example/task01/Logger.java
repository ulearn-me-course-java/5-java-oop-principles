package com.example.task01;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm:ss");

    private String getCurrentDateTime() {
        return LocalDateTime.now().format(FORMATTER);
    }

    public enum Level {
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }

    private String name;
    private static ArrayList<Logger> loggerList = new ArrayList<>();
    private Level level;

    public String getName(){
        return name;
    }

    public Level getLevel(){
        return level;
    }

    public void setLevel(Level level){
        this.level = level;
    }

    public Logger(String name, Level level){
        this.name = name;
        this.level = level;
        loggerList.add(this);
    }

    public static Logger getLogger(String name){
        for (Logger e : loggerList){
            if (e.getName().equals(name)) return e;
        }

        return new Logger(name, Level.DEBUG);
    }

    public void debug(String message){
        log(Level.DEBUG, message);
    }

    public void debug(String pattern, Object... args){
        log(Level.DEBUG, pattern, args);
    }

    public void info(String message){
        log(Level.INFO, message);
    }

    public void info(String pattern, Object... args){
        log(Level.INFO, pattern, args);
    }

    public void warning(String message){
        log(Level.WARNING, message);
    }

    public void warning(String pattern, Object... args){
        log(Level.WARNING, pattern, args);
    }

    public void error(String message){
        log(Level.ERROR, message);
    }

    public void error(String pattern, Object... args){
        log(Level.ERROR, pattern, args);
    }

    public void log(Level level, String message){
        if (level.ordinal() >= this.level.ordinal()){
            String datetime = getCurrentDateTime();
            String logMessage = String.format("[%s] %s %s - %s",
                    level, datetime, name, message);

            System.out.println(logMessage);
        }
    }

    public void log(Level level, String pattern, Object... args){
        if (level.ordinal() >= this.level.ordinal()){
            System.out.println(String.format(pattern, args));
        }
    }
}
