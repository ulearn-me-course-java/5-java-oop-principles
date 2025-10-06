package com.example.task02;

public class DiscontBill extends Bill{
    private final double discont;
    public DiscontBill(int discont) {
        this.discont = discont;
    }
    public String getDiscont() {
        return discont + "%";
    }

    @Override
    public long getPrice() {
        double disc = super.getPrice() * (discont / 100);

        double price = super.getPrice();
        return (long)Math.abs(disc - price);
    }

    public long getAbsoluteDiscont() {
        return super.getPrice()- getPrice();
    }
}
