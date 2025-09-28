package model;

import static model.constants.Colour.GREEN;
import static model.constants.Colour.RED;
import static model.constants.Discount.DEFAULT_DISCOUNT;
import static model.constants.Discount.RED_APPLE_DISCOUNT;

public class Apple extends Food {

    private final String colour;

    // Принимает три параметра: количество, цену и цвет яблок и устанавливает флаг isVegetarian
    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
        if (RED.equals(colour)) {
            return RED_APPLE_DISCOUNT; // Для красных яблок скидка должна быть равна 60%
        }
        return GREEN.equals(colour) ? DEFAULT_DISCOUNT : 0; //Для других яблок скидка 0

    }
}