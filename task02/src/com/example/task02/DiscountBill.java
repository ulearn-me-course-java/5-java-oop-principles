package com.example.task02;

public class DiscountBill extends Bill {
    private double discount;

    public DiscountBill(double discount){
        super();
        this.discount = discount;
    }

    public long getPrice(){
        long price = super.getPrice();
        return (long)(price * (1 - discount / 100.0));
    }

    public double getDiscountPercent(){
        return discount;
    }

    public long getDiscountAmount(){
        long price1 = super.getPrice();
        long price2 = getPrice();
        return price1 - price2;
    }
}
