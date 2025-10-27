package com.example.task04;

import java.util.ArrayList;
import java.util.List;

class MemoryHandler implements MessageHandler {
    private List<String> messages = new ArrayList<>();
    private MessageHandler target;
    private int maxMessages;

    public MemoryHandler(MessageHandler target, int maxMessages) {
        this.target = target;
        this.maxMessages = maxMessages;
    }

    public void handle(String message) {
        messages.add(message);

        if (messages.size() >= maxMessages) {
            flush(); // автоматическая отправка при заполнении
        }
    }

    public void flush() {
        for (String message : messages) {
            target.handle(message);
        }
        messages.clear(); // очищаем после отправки
    }
}
