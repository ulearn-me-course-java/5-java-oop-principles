package com.example.task04;

import java.util.ArrayList;

public class MemoryHandler implements MessageHandler {
    private ArrayList<String> memory = new ArrayList<>();
    private int limit = 10;
    private ConsoleHandler handler = new ConsoleHandler();

    @Override
    public void handle(String message) {
        if (memory.size() < limit) {
            memory.add(message);
        } else {
            for (String element : memory) {
                handler.handle(element);
            }
            memory.clear();
        }
    }
}