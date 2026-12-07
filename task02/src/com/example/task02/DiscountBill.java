package com.example.task02;

/**
 * Счет к оплате с учетом скидки
 */
public class DiscountBill extends Bill {

    private final int discount;

    /**
     * Создает счет со скидкой
     *
     * @param discount размер скидки в процентах (от 0 до 100)
     */
    public DiscountBill(int discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.discount = discount;
    }

    /**
     * Возвращает размер скидки в процентах
     *
     * @return процент скидки
     */
    public int getDiscount() {
        return discount;
    }

    /**
     * Подсчитывает итоговую стоимость покупки с учетом скидки
     *
     * @return стоимость покупки за вычетом скидки
     */
    @Override
    public long getPrice() {
        long basePrice = super.getPrice();
        return basePrice - (basePrice * discount) / 100;
        //discount это int, поэтому "basePrice * (discount / 100)" будет почти всегда ноль, кроме 100/100.
    }

    /**
     * Подсчитывает абсолютное значение скидки
     *
     * @return разница между базовой стоимостью и стоимостью со скидкой
     */
    public long absoluteDiscount() {
        return super.getPrice() - getPrice();
    }
}