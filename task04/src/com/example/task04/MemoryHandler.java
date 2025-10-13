package com.example.task04;

import java.util.ArrayList;
import java.util.List;

public class MemoryHandler implements MessageHandler {

    private final MessageHandler targetHandler;
    private final int bufferSize;
    private final List<String> buffer;

    public MemoryHandler(MessageHandler targetHandler, int bufferSize) {
        this.targetHandler = targetHandler;
        this.bufferSize = bufferSize;
        this.buffer = new ArrayList<>(bufferSize);
    }

    public MemoryHandler(MessageHandler targetHandler) {
        this(targetHandler, 100);
    }

    @Override
    public void handle(String message) {
        synchronized (buffer) {
            buffer.add(message);
            if (buffer.size() >= bufferSize) {
                flush();
            }
        }
    }

    public void flush() {
        synchronized (buffer) {
            for (String message : buffer) {
                targetHandler.handle(message);
            }
            buffer.clear();
        }
    }

    public int getBufferCount() {
        synchronized (buffer) {
            return buffer.size();
        }
    }

    @Override
    public void close() {
        flush();
        targetHandler.close();
    }
}