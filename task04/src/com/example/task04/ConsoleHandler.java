package com.example.task04;

public class ConsoleHandler implements MessageHandler {
    /**
     * Выводит сообщение
     */
    @Override
    public void log(String message) {
        System.out.println(message);
    }
}
