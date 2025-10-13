package com.example.task04;

public interface MessageHandler {

    void handle(String message);
    default void close() {
        // По умолчанию ничего не делаем
    }
}