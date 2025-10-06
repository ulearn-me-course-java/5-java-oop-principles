package com.example.task01;


import java.lang.reflect.Array;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Logger {
    private final String name;
    private static ArrayList<Logger> listLoggers;
    private LogLevel logLevel;
    public Logger(String name){
        this.name = name;
    }
    public Logger(){
        this.name = "Logger";
    }

    public String getName(){
        return name;
    }
    public static Logger getLogger(String name){
        for(Logger i : listLoggers){
            if(i.name .equals(name)){
                return i;
            }
        }
        Logger newLogger = new Logger(name);
        listLoggers.add(newLogger);
        return newLogger;
    }
    public LogLevel getLevel(){
        return logLevel;
    }
    public void setLevel(LogLevel logLevel){
        this.logLevel = logLevel;
    }

    public void error(String message){
        log(LogLevel.ERROR, message);
    }
    public void error(String format, Object... args){
        log(LogLevel.ERROR, format, args);
    }

    public void warning(String message){
        log(LogLevel.WARNING, message);
    }
    public void warning(String format, Object... args){
        log(LogLevel.WARNING, format, args);
    }

    public void info(String message){
        log(LogLevel.INFO, message);
    }
    public void info(String format, Object... args){
        log(LogLevel.INFO, format, args);
    }

    public void debug(String message){
        log(LogLevel.DEBUG, message);
    }
    public void debug(String format, Object... args){
        log(LogLevel.DEBUG,format,args);
    }

    public void log(LogLevel logLevel, String message){

        if(logLevel.compareTo(this.logLevel) >= 0){
            System.out.println(formatMessage(logLevel, message));
        }
    }
    public void log(LogLevel logLevel, String format, Object... args){
        if(logLevel.compareTo(this.logLevel) >= 0){
            System.out.println(formatMessage(logLevel, String.format(format, args)));
        }
    }

    private String formatMessage(LogLevel logLevel, String Message){
        String date = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());

        return String.format("[%s] %s  %s - %s", logLevel.name(), date, this.name, Message);
    }
}
