package com.example.task03;

/**
 * Временной интервал, заданный в часах.
 */
public class Hours implements TimeUnit {

    private static final long MILLIS_IN_HOUR = 3_600_000L;
    private static final long SECONDS_IN_HOUR = 3600L;
    private static final long MINUTES_IN_HOUR = 60L;

    private final long amount;

    /**
     * Создаёт интервал в часах.
     *
     * @param amount количество часов
     */
    public Hours(long amount) {
        this.amount = amount;
    }

    /**
     * Конвертирует часы в миллисекунды.
     *
     * @return количество миллисекунд
     */
    @Override
    public long toMillis() {
        return amount * MILLIS_IN_HOUR;
    }

    /**
     * Конвертирует часы в секунды.
     *
     * @return количество секунд
     */
    @Override
    public long toSeconds() {
        return amount * SECONDS_IN_HOUR;
    }

    /**
     * Конвертирует часы в минуты.
     *
     * @return количество минут
     */
    @Override
    public long toMinutes() {
        return amount * MINUTES_IN_HOUR;
    }

    /**
     * Возвращает исходное количество часов.
     *
     * @return количество часов
     */
    @Override
    public long getHours() {
        return amount;
    }
}