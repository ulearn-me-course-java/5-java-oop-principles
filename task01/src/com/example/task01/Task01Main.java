package com.example.task01;

public class Task01Main {
    public static void main(String[] args) {
        Logger logger1 = new Logger("Biba");
        logger1.setLevel(LogLevel.DEBUG);
        logger1.log(LogLevel.DEBUG, "Boba!");
    }
}
