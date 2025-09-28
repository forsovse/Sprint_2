package model;

public class Meat extends Food {

    public Meat(int amount, double price) {
        super(amount, price, false); // Принимает два входных параметра — количество и цену и устанавливает для флага isVegetarian значение
    }

    @Override
    public double getDiscount() {
        return 0; // классы, реализующие интерфейс Discountable, возвращают значение 0
    }
}