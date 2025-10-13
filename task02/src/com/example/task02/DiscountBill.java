package com.example.task02;

public class DiscountBill extends Bill {
    private final double discount;

    public DiscountBill(double discount) {
        this.discount = discount;
    }

    /**
     * Подсчитывает общую сумму покупки с учетом скидки
     *
     * @return общую стоимость покупки с учетом скидки
     */
    @Override
    public long getPrice() {
        return (long)(super.getPrice() * (1 - discount / 100));
    }

    /**
     * Возвращает размер скидки (в процентах)
     *
     * @return размер скидки (в процентах)
     */
    public String getDiscount() {
        return discount + "%";
    }

    /**
     * Подсчитывает абсолютное значение скидки
     *
     * @return абсолютное значение скидки
     */
    public long getBenefit() {
        return super.getPrice() - getPrice();
    }
}
