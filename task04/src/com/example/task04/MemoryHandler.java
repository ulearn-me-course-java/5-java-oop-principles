package com.example.task04;

import java.util.ArrayList;

public class MemoryHandler implements MessageHandler{
    private final ArrayList<String> messages = new ArrayList<>();
    private final MessageHandler proxyHandler; //для использования разных обработчиков для вывода
    private final int messageLimit; //кол-во после которого сбрасываем сообщения

    public MemoryHandler(MessageHandler proxyHandler, int messageLimit) {
        this.proxyHandler = proxyHandler;
        this.messageLimit = messageLimit;
    }

    @Override
    public void log(String message) {
        messages.add(message);
        if (messages.size() >= messageLimit) {
            explicitLog();
        }
    }

    //метод для явного вызова и аккумулирования сообщения в памяти
    public void explicitLog() {
        for (String msg : messages) {
            proxyHandler.log(msg);
        }
        messages.clear();
    }
}
