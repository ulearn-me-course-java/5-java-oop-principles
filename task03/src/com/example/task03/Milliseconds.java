package com.example.task03;

/**
 * Интервал в миллисекундах
 */
public class Milliseconds implements TimeUnit {

    private static final double MILLIS_IN_SECOND = 1000.0;
    private static final double MILLIS_IN_MINUTE = 60_000.0;
    private static final double MILLIS_IN_HOUR = 3_600_000.0;

    private final long amount;

    /**
     * Создаёт интервал в миллисекундах.
     *
     * @param amount количество миллисекунд
     */
    public Milliseconds(long amount) {
        this.amount = amount;
    }

    /**
     * Возвращает исходное количество миллисекунд.
     *
     * @return количество миллисекунд
     */
    @Override
    public long toMillis() {
        return amount;
    }

    /**
     * Конвертирует миллисекунды в секунды с округлением до ближайшего целого.
     *
     * @return количество секунд
     */
    @Override
    public long toSeconds() {
        return Math.round(amount / MILLIS_IN_SECOND);
    }

    /**
     * Конвертирует миллисекунды в минуты с округлением до ближайшего целого.
     *
     * @return количество минут
     */
    @Override
    public long toMinutes() {
        return Math.round(amount / MILLIS_IN_MINUTE);
    }

    /**
     * Конвертирует миллисекунды в часы с округлением до ближайшего целого.
     *
     * @return количество часов
     */
    @Override
    public long getHours() {
        return Math.round(amount / MILLIS_IN_HOUR);
    }
}