package com.example.task03;

public class Minutes implements TimeUnit {
    private final long amount;  // Количество минут

    public Minutes(long amount) {
        this.amount = amount;
    }

    @Override
    public long toMillis() {
        return amount * 60 * 1000;
    }

    @Override
    public long toSeconds() {
        return amount * 60;  // Переводим минуты в секунды, 1 минута = 60 секунд
    }

    @Override
    public long toMinutes() {
        return amount;  // Просто возвращаем количество минут
    }

    @Override
    public long toHours() {
        return amount / 60;  // Переводим минуты в часы
    }
}
