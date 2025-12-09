package com.example.task03;

public class Hours implements TimeUnit {
    private final long amount;

    public Hours(long amount){
        this.amount = amount;
    }

    /**
     * Возвращает продолжительность текущего интервала, пересчитанного в миллисекундах.
     *
     * @return количество миллисекунд в текущем интервале
     */
    @Override
    public long toMillis(){
        return amount*60*60*1000;
    }

    /**
     * Возвращает продолжительность текущего интервала, пересчитанного в секундах.
     * При необходимости округлять по обычным правилам округления (число, меньшее 0.5 переходит в 0, большее или равное - в 1)
     *
     * @return количество секунд в текущем интервале
     */
    @Override
    public long toSeconds(){
        return amount*60*60;
    }

    /**
     * Возвращает продолжительность текущего интервала, пересчитанного в минутах.
     * При необходимости округлять по обычным правилам округления (число, меньшее 0.5 переходит в 0, большее или равное - в 1)
     *
     * @return количество минут в текущем интервале
     */
    @Override
    public long toMinutes(){
        return amount*60;
    }

    @Override
    public long toHours(){
        return amount;
    }
}
