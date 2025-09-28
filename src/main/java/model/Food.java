package model;

// Абстрактный класс с полями
public abstract class Food implements Discountable {
    private final int amount; //количество продукта в килограммах (целое число)
    private final double price; //цена за единицу (вещественное число)
    private final boolean isVegetarian; //флаг, который показывает, вегетарианский ли продукт

    //Поля должны быть доступны только из классов-потомков
    protected Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public int getAmount() {
        return amount;
    }

    public double getPrice() {
        return price;
    }

    public boolean isVegetarian() {
        return isVegetarian;
   }
}