package model;

import service.ShoppingCart;

import static model.constants.Colour.RED;
import static model.constants.Colour.GREEN;

public class Main {

    public static void main(String[] args) {
        // Инициализация продуктов
        Food[] products = new Food[] {
            new Meat(5, 100.0),
            new Apple(10, 50.0, RED),
            new Apple(8, 60.0, GREEN),
        };

        ShoppingCart cart = new ShoppingCart(products); // Создание корзины

        // Вывод значении для созданной корзины
        System.out.println("Общая сумма товаров без скидки: " + cart.getSumTotalWithoutDiscount() + " руб."); // Сумма товаров без скидки
        System.out.println("Общая сумма товаров со скидкой: " + cart.getSumTotalWithDiscount() + " руб."); // Сумма товаров со скидкой
        System.out.println("Сумма вегетарианских товаров без скидки: " + cart.getVegSumTotalWithoutDiscount() + " руб."); // Сумма веганских товаров без скидки
    }
}