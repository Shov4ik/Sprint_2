package model.service;

import model.Discountable;
import model.Food;

public class ShoppingCart {

    private final Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPrice() {
        double total = 0;
        for (Food item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public double getTotalPriceWithDiscount() {
        double total = 0;
        for (Food item : items) {
            if (item instanceof Discountable discountable) {
                total += item.getTotalPrice() * (1 - discountable.getDiscount());
            } else {
                total += item.getTotalPrice();
            }
        }
        return total;
    }

    public double getVegetarianTotalPrice() {
        double total = 0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                total += item.getTotalPrice();
            }
        }
        return total;
    }
}
