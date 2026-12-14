package com.example.task03;

/**
 * Интервал в минутах
 */
public class Minutes implements TimeUnit {

    private static final long MILLIS_IN_MINUTE = 60_000L;
    private static final long SECONDS_IN_MINUTE = 60L;
    private static final double MINUTES_IN_HOUR = 60.0;

    private final long amount;

    /**
     * Создаёт интервал в минутах.
     *
     * @param amount количество минут
     */
    public Minutes(long amount) {
        this.amount = amount;
    }

    /**
     * Конвертирует минуты в миллисекунды.
     *
     * @return количество миллисекунд
     */
    @Override
    public long toMillis() {
        return amount * MILLIS_IN_MINUTE;
    }

    /**
     * Конвертирует минуты в секунды.
     *
     * @return количество секунд
     */
    @Override
    public long toSeconds() {
        return amount * SECONDS_IN_MINUTE;
    }

    /**
     * Возвращает исходное количество минут.
     *
     * @return количество минут
     */
    @Override
    public long toMinutes() {
        return amount;
    }

    /**
     * Конвертирует минуты в часы с округлением до ближайшего целого.
     *
     * @return количество часов
     */
    @Override
    public long getHours() {
        return Math.round(amount / MINUTES_IN_HOUR);
    }
}