package com.example.task02;

public class Task02Main {

    private static final Item ITEM1 = new Item("Товар 1", 10);
    private static final Item ITEM2 = new Item("Товар 2", 20);
    private static final Item ITEM3 = new Item("Товар 3", 30);
    private static final Item ITEM4 = new Item("Товар 4", 40);
    private static final Item ITEM5 = new Item("Товар 5", 50);
    private static final Item ITEM6 = new Item("Товар 6", 60);

    public static void main(String[] args) {
        // Проверка исходного класса Bill
        System.out.println("\n--- Проверка Bill ---");
        Bill bill = new Bill();
        bill.add(ITEM1, 10);
        bill.add(ITEM3, 3);
        bill.add(ITEM6, 1);
        System.out.println(bill);
        bill.add(ITEM3, 3);
        System.out.println(bill);

        // Проверка моего класса DiscountBill
        System.out.println("\n--- Проверка DiscountBill ---");
        DiscountBill discountBill = new DiscountBill(20);
        discountBill.add(ITEM1, 10);
        discountBill.add(ITEM3, 3);
        discountBill.add(ITEM6, 1);

        // Проверка полиморфного вызова getPrice() внутри Bill.toString() (ожидается 200)
        System.out.println(discountBill);
        System.out.printf("Скидка: %d%%, абсолютная скидка: %d%n%n",
                discountBill.getDiscount(), discountBill.absoluteDiscount());

        // Проверка пересчета после добавления товаров (Изначально 340 -> со скидкой 272, абсолютная скидка 68)
        discountBill.add(ITEM3, 3);
        System.out.println(discountBill);
        System.out.printf("Скидка: %d%%, абсолютная скидка: %d%n%n",
                discountBill.getDiscount(), discountBill.absoluteDiscount());
    }
}