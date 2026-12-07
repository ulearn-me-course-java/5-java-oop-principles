package com.example.task02;

import java.util.ArrayList;
import java.util.List;

/**
 * Счет к оплате
 */
public class Bill {
    private List<BillItem> items = new ArrayList<>();

    /**
     * Добавляет товар в корзину
     *
     * @param item товар
     * @param amount количество
     */
    public void add(Item item, int amount) {
        boolean found = false;
        for (BillItem billItem: items) {
            if (billItem.item.equals(item)) {
                found = true;
                billItem.amount += amount;
                break;
            }
        }
        if (!found) {
            items.add(new BillItem(item, amount));
        }
    }

    /**
     * Подсчитывает общую сумму покупки
     *
     * @return общую стоимость покупки
     */
    public long getPrice() {
        long price = 0;
        for (BillItem billItem: items) {
            price += billItem.item.getPrice() * billItem.amount;
        }
        return price;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Счет к оплате\n");
        for(BillItem billItem : items) {
            sb.append(billItem.item.getName()).append('(').append(billItem.amount).append(')');
            sb.append('\n');
        }
        sb.append("Сумма к оплате: ").append(getPrice());
        return sb.toString();
    }

    private static class BillItem {
        final Item item;
        int amount;

        BillItem(Item item, int amount) {
            this.item = item;
            this.amount = amount;
        }
    }
}
