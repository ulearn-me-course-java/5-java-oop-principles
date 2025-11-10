package com.example.task02;

public class Task02Main {
    public static void main(String[] args) {
        // Создаем товары
        Item milk = new Item("Молоко", 80);
        Item bread = new Item("Хлеб", 40);
        Item cheese = new Item("Сыр", 200);


        DiscountBill bill = new DiscountBill(20); // Создаем счет со скидкой 20%

        bill.add(milk, 2);   // 2 * 80 = 160
        bill.add(bread, 1);  // 1 * 40 = 40
        bill.add(cheese, 1); // 1 * 200 = 200
        // Итого без скидки: 400

        System.out.println("Размер скидки: " + bill.getDiscount());
        System.out.println("Абсолютная скидка: " + bill.getAbsoluteDiscount() + " руб.");
        System.out.println("Общая сумма со скидкой: " + bill.getPrice());

        System.out.println("\n" + bill.toString());
    }
}