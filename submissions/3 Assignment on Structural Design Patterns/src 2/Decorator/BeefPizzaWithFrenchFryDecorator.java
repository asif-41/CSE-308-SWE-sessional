package Decorator;

import FOOD.Appetizer.Appetizer;
import FOOD.Appetizer.FrenchFry;
import FOOD.Pizza.Pizza;

public class BeefPizzaWithFrenchFryDecorator extends Decorator {

    Appetizer appetizer;

    public BeefPizzaWithFrenchFryDecorator(Pizza pizza) {
        super(pizza);

        appetizer = new FrenchFry();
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
