package FOOD.Pizza;

public class VegPizza implements Pizza {

    private String name;
    private double price;


    public VegPizza(){

        name = "Veg Pizza";
        price = 170.0;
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
