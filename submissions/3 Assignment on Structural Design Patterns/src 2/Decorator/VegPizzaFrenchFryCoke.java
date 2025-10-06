package Decorator;

import FOOD.Appetizer.Appetizer;
import FOOD.Appetizer.FrenchFry;
import FOOD.Drink.Coke;
import FOOD.Drink.Drink;
import FOOD.Pizza.Pizza;

public class VegPizzaFrenchFryCoke extends Decorator{

    Appetizer appetizer;
    Drink drink;

    public VegPizzaFrenchFryCoke(Pizza pizza) {
        super(pizza);

        appetizer = new FrenchFry();
        drink = new Coke();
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
