package FOOD.Pizza;

public class BeefPizza implements Pizza {

    private String name;
    private double price;


    public BeefPizza(){

        name = "Beef Pizza";
        price = 200.0;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }
}
