package com.example.task02;
/*
  Необходимо реализовать класс DiscountBill, который должен расширять (наследовать) класс Bill,
  добавляя к счету новое поле - скидка. Итоговая стоимость должна расчитываться как общая стоимость,
  расчитанная базовым классом, за вычетом процента по скидке.
  Также должен быть метод получения размера скидки (в процентах)
  и абсолютного значения скидки (разница между суммой и суммой со скидкой).
 */
public class DiscountBill extends Bill {

    private int discount;

    public DiscountBill(int discount){
        this.discount = discount;
    }

    public int getDiscount() {
        return discount;
    }

    public String getDiscountPercentage()
    {
        return discount+"%";
    }
    public long getAbsDiscount()
    {
        return super.getPrice() - getPrice();
    }
    public void setDiscount(int discount)
    {
        this.discount = discount;
    }

    @Override
    public long getPrice()
    {
        long price = super.getPrice();
        double discountedPrice = price * (1 - discount / 100.0);
        return Math.round(discountedPrice);
    }
}
