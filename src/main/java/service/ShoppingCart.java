package service;

import model.Food;

public class ShoppingCart {

    private final Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    //получить общую сумму товаров в корзине без скидки
    public double getSumTotalWithoutDiscount() {
        double sumtotal = 0.0;
        for (Food item : items) {
            sumtotal += item.getPrice() * item.getAmount();
        }
        return sumtotal;
    }

    //получить общую сумму товаров в корзине со скидкой
    public double getSumTotalWithDiscount() {
        double sumtotal = 0.0;
        for (Food item : items) {
            double discount = item.getDiscount();
            double priceWithDiscount = item.getPrice() * (1 - (discount / 100));
            sumtotal += priceWithDiscount * item.getAmount();
        }
        return sumtotal;
    }

    //получить общую сумму всех вегетарианских продуктов в корзине без скидки
    public double getVegSumTotalWithoutDiscount() {
        double sumtotal = 0.0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                sumtotal += item.getPrice() * item.getAmount();
            }
        }
        return sumtotal;
    }
}