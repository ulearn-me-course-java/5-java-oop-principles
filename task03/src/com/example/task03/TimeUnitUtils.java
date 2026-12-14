package com.example.task03;

import java.util.Objects;

/**
 * Класс, в котором собраны методы для работы с {@link TimeUnit}
 */
public final class TimeUnitUtils {

    /**
     * Приватный конструктор для предотвращения создания экземпляров утилитного класса.
     */
    private TimeUnitUtils() {
    }

    /**
     * Конвертирует произвольный временной интервал в миллисекунды.
     *
     * @param unit исходный временной интервал
     * @return интервал в миллисекундах
     * @throws NullPointerException если {@code unit} равен {@code null}
     */
    public static Milliseconds toMillis(TimeUnit unit) {
        Objects.requireNonNull(unit, "TimeUnit must not be null");
        return new Milliseconds(unit.toMillis());
    }

    /**
     * Конвертирует произвольный временной интервал в секунды.
     *
     * @param unit исходный временной интервал
     * @return интервал в секундах
     * @throws NullPointerException если {@code unit} равен {@code null}
     */
    public static Seconds toSeconds(TimeUnit unit) {
        Objects.requireNonNull(unit, "TimeUnit must not be null");
        return new Seconds(unit.toSeconds());
    }

    /**
     * Конвертирует произвольный временной интервал в минуты.
     *
     * @param unit исходный временной интервал
     * @return интервал в минутах
     * @throws NullPointerException если {@code unit} равен {@code null}
     */
    public static Minutes toMinutes(TimeUnit unit) {
        Objects.requireNonNull(unit, "TimeUnit must not be null");
        return new Minutes(unit.toMinutes());
    }

    /**
     * Конвертирует произвольный временной интервал в часы.
     *
     * @param unit исходный временной интервал
     * @return интервал в часах
     * @throws NullPointerException если {@code unit} равен {@code null}
     */
    public static Hours toHours(TimeUnit unit) {
        Objects.requireNonNull(unit, "TimeUnit must not be null");
        return new Hours(unit.getHours());
    }
}