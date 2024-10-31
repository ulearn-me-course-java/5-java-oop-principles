package com.example.task02;

public class DiscountBill extends Bill {
    private final int discount;


    public DiscountBill(int discount) {
        this.discount = discount;
    }

    public int getDiscountPercentage() {
        return discount;
    }

    public double getDiscountAmount() {
        long originalPrice = super.getPrice();
        return (originalPrice * discount / 100.0);
    }



    public double getPriceWithDiscount() {
        double originalPrice = super.getPrice();
        return originalPrice - getDiscountAmount();
    }
    public double getPriceWithoutDiscount() {
        return (double) super.getPrice();
    }

}
