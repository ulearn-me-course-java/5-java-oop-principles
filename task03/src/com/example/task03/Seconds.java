package com.example.task03;

/**
 * Интервал в секундах
 */
public class Seconds implements TimeUnit {

    private static final long MILLIS_IN_SECOND = 1000L;
    private static final double SECONDS_IN_MINUTE = 60.0;
    private static final double SECONDS_IN_HOUR = 3600.0;

    private final long amount;

    /**
     * Создаёт интервал в секундах.
     *
     * @param amount количество секунд
     */
    public Seconds(long amount) {
        this.amount = amount;
    }

    /**
     * Конвертирует секунды в миллисекунды.
     *
     * @return количество миллисекунд
     */
    @Override
    public long toMillis() {
        return amount * MILLIS_IN_SECOND;
    }

    /**
     * Возвращает исходное количество секунд.
     *
     * @return количество секунд
     */
    @Override
    public long toSeconds() {
        return amount;
    }

    /**
     * Конвертирует секунды в минуты с округлением до ближайшего целого.
     *
     * @return количество минут
     */
    @Override
    public long toMinutes() {
        return Math.round(amount / SECONDS_IN_MINUTE);
    }

    /**
     * Конвертирует секунды в часы с округлением до ближайшего целого.
     *
     * @return количество часов
     */
    @Override
    public long getHours() {
        return Math.round(amount / SECONDS_IN_HOUR);
    }
}