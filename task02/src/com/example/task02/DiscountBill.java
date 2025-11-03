package com.example.task02;

public class DiscountBill extends Bill {
    private final double discount;

    public DiscountBill(double discount){
        this.discount = discount;
    }

    @Override
    public long getPrice(){
        return (long) (super.getPrice() - super.getPrice() * this.discount);
    }

    public double getDiscount(){
        return this.discount * 100;
    }

    public long getAbsoluteDiscount(){
        return super.getPrice() - this.getPrice();
    }
}
