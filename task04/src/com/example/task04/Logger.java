package com.example.task04;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Логгер с поддержкой уровней важности и множественных обработчиков вывода сообщений.
 * Реализует паттерн Multiton (один экземпляр на уникальное имя).
 */
public class Logger {

    /**
     * Уровни важности сообщений логгера в порядке возрастания приоритета.
     */
    public enum Level {
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }

    private static final Map<String, Logger> LOGGERS = new ConcurrentHashMap<>();
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm:ss");

    private final String name;
    private final List<MessageHandler> handlers = new ArrayList<>();
    private Level level = Level.DEBUG;

    /**
     * Приватный конструктор для контроля создания экземпляров через {@link #getLogger(String)}.
     *
     * @param name имя логгера
     */
    private Logger(String name) {
        this.name = name;
    }

    /**
     * Возвращает экземпляр логгера по имени. При повторном вызове с тем же именем возвращает
     * ранее созданный экземпляр.
     *
     * @param name имя логгера
     * @return экземпляр {@link Logger}
     * @throws NullPointerException если {@code name} равен {@code null}
     */
    public static Logger getLogger(String name) {
        Objects.requireNonNull(name, "Имя логгера не может быть null");
        return LOGGERS.computeIfAbsent(name, Logger::new);
    }

    /**
     * Возвращает имя логгера.
     *
     * @return имя логгера
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает текущий минимальный уровень важности логируемых сообщений.
     *
     * @return текущий уровень важности
     */
    public Level getLevel() {
        return level;
    }

    /**
     * Устанавливает минимальный уровень важности логируемых сообщений.
     *
     * @param level новый уровень важности
     * @throws NullPointerException если {@code level} равен {@code null}
     */
    public void setLevel(Level level) {
        this.level = Objects.requireNonNull(level, "Уровень логирования не может быть null");
    }

    /**
     * Регистрирует новый обработчик сообщений в логгере.
     *
     * @param handler обработчик сообщений
     * @throws NullPointerException если {@code handler} равен {@code null}
     */
    public void addHandler(MessageHandler handler) {
        Objects.requireNonNull(handler, "Обработчик не может быть null");
        if (!handlers.contains(handler)) {
            handlers.add(handler);
        }
    }

    /**
     * Удаляет обработчик сообщений из логгера.
     *
     * @param handler удаляемый обработчик
     * @return {@code true}, если обработчик был найден и удалён
     */
    public boolean removeHandler(MessageHandler handler) {
        return handlers.remove(handler);
    }

    /**
     * Возвращает неизменяемый список подключённых обработчиков сообщений.
     *
     * @return список обработчиков
     */
    public List<MessageHandler> getHandlers() {
        return Collections.unmodifiableList(handlers);
    }

    /**
     * Логирует сообщение с уровнем {@link Level#DEBUG}.
     *
     * @param message текст сообщения
     */
    public void debug(String message) {
        log(Level.DEBUG, message);
    }

    /**
     * Логирует форматированное сообщение с уровнем {@link Level#DEBUG}.
     *
     * @param message шаблон сообщения
     * @param args    аргументы форматирования
     */
    public void debug(String message, Object... args) {
        log(Level.DEBUG, message, args);
    }

    /**
     * Логирует сообщение с уровнем {@link Level#INFO}.
     *
     * @param message текст сообщения
     */
    public void info(String message) {
        log(Level.INFO, message);
    }

    /**
     * Логирует форматированное сообщение с уровнем {@link Level#INFO}.
     *
     * @param message шаблон сообщения
     * @param args    аргументы форматирования
     */
    public void info(String message, Object... args) {
        log(Level.INFO, message, args);
    }

    /**
     * Логирует сообщение с уровнем {@link Level#WARNING}.
     *
     * @param message текст сообщения
     */
    public void warning(String message) {
        log(Level.WARNING, message);
    }

    /**
     * Логирует форматированное сообщение с уровнем {@link Level#WARNING}.
     *
     * @param message шаблон сообщения
     * @param args    аргументы форматирования
     */
    public void warning(String message, Object... args) {
        log(Level.WARNING, message, args);
    }

    /**
     * Логирует сообщение с уровнем {@link Level#ERROR}.
     *
     * @param message текст сообщения
     */
    public void error(String message) {
        log(Level.ERROR, message);
    }

    /**
     * Логирует форматированное сообщение с уровнем {@link Level#ERROR}.
     *
     * @param message шаблон сообщения
     * @param args    аргументы форматирования
     */
    public void error(String message, Object... args) {
        log(Level.ERROR, message, args);
    }

    /**
     * Форматирует сообщение и передаёт его всем зарегистрированным обработчикам,
     * если уровень важности не ниже установленного в логгере.
     *
     * @param level   уровень важности сообщения
     * @param message текст сообщения
     * @throws NullPointerException если {@code level} равен {@code null}
     */
    public void log(Level level, String message) {
        Objects.requireNonNull(level, "Уровень сообщения не может быть null");
        if (level.ordinal() < this.level.ordinal()) {
            return;
        }
        String timestamp = LocalDateTime.now().format(DATE_TIME_FORMATTER);
        String formattedMessage = String.format("[%s] %s %s - %s", level, timestamp, name, message);
        for (MessageHandler handler : handlers) {
            handler.handle(formattedMessage);
        }
    }

    /**
     * Подставляет аргументы в шаблон и логирует сообщение, если его уровень важности
     * не ниже установленного в логгере.
     *
     * @param level   уровень важности сообщения
     * @param message шаблон сообщения
     * @param args    аргументы для подстановки в шаблон
     * @throws NullPointerException если {@code level} равен {@code null}
     */
    public void log(Level level, String message, Object... args) {
        Objects.requireNonNull(level, "Уровень сообщения не может быть null");
        if (level.ordinal() < this.level.ordinal()) {
            return;
        }
        log(level, String.format(message, args));
    }
}