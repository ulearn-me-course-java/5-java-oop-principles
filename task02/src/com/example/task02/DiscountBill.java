package com.example.task02;

public class DiscountBill extends Bill{
    private final double discount;

    public  DiscountBill(double discount){
        this.discount = discount;
    }

    public long TotalPrice(){
        return (long)(super.getPrice() - (super.getPrice() * (discount / 100)));
    }

    public String getDiscount(){
        return discount + "%";
    }

    public long AbsoluteDiscount(){
        return super.getPrice() - TotalPrice();
    }
}
