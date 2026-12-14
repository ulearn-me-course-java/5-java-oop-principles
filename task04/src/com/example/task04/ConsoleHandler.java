package com.example.task04;

/**
 * Обработчик сообщений, выводящий логи в стандартный поток вывода (консоль).
 */
public class ConsoleHandler implements MessageHandler {

    /**
     * Выводит сообщение в консоль с переводом строки.
     *
     * @param message отформатированное сообщение логгера
     */
    @Override
    public void handle(String message) {
        System.out.println(message);
    }
}