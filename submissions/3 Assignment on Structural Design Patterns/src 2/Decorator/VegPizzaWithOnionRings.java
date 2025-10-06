package Decorator;

import FOOD.Appetizer.Appetizer;
import FOOD.Appetizer.OnionRing;
import FOOD.Pizza.Pizza;

public class VegPizzaWithOnionRings extends Decorator {

    Appetizer appetizer;

    public VegPizzaWithOnionRings(Pizza pizza) {
        super(pizza);
        appetizer = new OnionRing();
    }

    @Override
    public String getName() {
        return super.getName() + " with " + appetizer.getName();
    }

    @Override
    public double getPrice() {
        return super.getPrice() + appetizer.getPrice();
    }
}
