package Decorator;

import FOOD.Pizza.Pizza;

public class Decorator implements Pizza {

    protected Pizza pizza;

    public Decorator(Pizza pizza){
        this.pizza = pizza;
    }

    @Override
    public String getName() {
        return pizza.getName();
    }

    @Override
    public double getPrice() {
        return pizza.getPrice();
    }
}
