package Decorator;

import FOOD.Appetizer.Appetizer;
import FOOD.Appetizer.FrenchFry;
import FOOD.Appetizer.OnionRing;
import FOOD.Drink.Coffee;
import FOOD.Drink.Coke;
import FOOD.Drink.Drink;
import FOOD.Pizza.Pizza;

public class VegPizzaOnionRingCoffee extends Decorator {

    Appetizer appetizer;
    Drink drink;

    public VegPizzaOnionRingCoffee(Pizza pizza) {
        super(pizza);

        appetizer = new OnionRing();
        drink = new Coffee();
    }

    @Override
    public String getName() {
        return super.getName() + " with " + appetizer.getName() + " with " + drink.getName();
    }

    @Override
    public double getPrice() {
        return super.getPrice() + appetizer.getPrice() + drink.getPrice();
    }
}
