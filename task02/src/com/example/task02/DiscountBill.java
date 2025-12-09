package com.example.task02;

public class DiscountBill extends Bill{
    public final double discount;

    public DiscountBill(double discout){
        this.discount = discout;
    }

    /**
     * Подсчитывает общую сумму покупки с учётом скидки
     *
     * @return общую стоимость покупки с учётом скидки
     */
    @Override
    public long getPrice() {
        return (long) (super.getPrice()*(1-discount/100));
    }

    //Размер скидки в процентах
    public String getDiscount(){
        return "%" + discount;
    }

    //Абсолютное значение скидки
    public long getBenefit(){
        return super.getPrice() - getPrice();
    }
}
