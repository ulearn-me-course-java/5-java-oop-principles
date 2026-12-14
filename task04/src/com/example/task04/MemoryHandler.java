package com.example.task04;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Прокси-обработчик, накапливающий сообщения в оперативной памяти и отправляющий их
 * в целевой обработчик пакетами при достижении лимита или принудительном сбросе.
 */
public class MemoryHandler implements MessageHandler {

    private final MessageHandler targetHandler;
    private final int maxBufferSize;
    private final List<String> buffer;

    /**
     * Создаёт буферизующий прокси-обработчик.
     *
     * @param targetHandler целевой обработчик, куда сбрасываются накопленные сообщения
     * @param maxBufferSize максимальный размер буфера, при достижении которого происходит автоматический сброс
     * @throws NullPointerException     если {@code targetHandler} равен {@code null}
     * @throws IllegalArgumentException если {@code maxBufferSize <= 0}
     */
    public MemoryHandler(MessageHandler targetHandler, int maxBufferSize) {
        this.targetHandler = Objects.requireNonNull(targetHandler, "Целевой обработчик не может быть null");
        if (maxBufferSize <= 0) {
            throw new IllegalArgumentException("Размер буфера должен быть положительным числом");
        }
        this.maxBufferSize = maxBufferSize;
        this.buffer = new ArrayList<>(maxBufferSize);
    }

    /**
     * Добавляет сообщение в буфер памяти. При заполнении буфера инициирует сброс в целевой обработчик.
     *
     * @param message отформатированное сообщение логгера
     */
    @Override
    public void handle(String message) {
        buffer.add(message);
        if (buffer.size() >= maxBufferSize) {
            flush();
        }
    }

    /**
     * Принудительно передаёт все накопленные сообщения в целевой обработчик и очищает буфер.
     */
    public void flush() {
        if (buffer.isEmpty()) {
            return;
        }
        for (String message : buffer) {
            targetHandler.handle(message);
        }
        buffer.clear();
    }

    /**
     * Возвращает текущее количество сообщений в буфере.
     *
     * @return количество буферизованных сообщений
     */
    public int getBufferedCount() {
        return buffer.size();
    }
}