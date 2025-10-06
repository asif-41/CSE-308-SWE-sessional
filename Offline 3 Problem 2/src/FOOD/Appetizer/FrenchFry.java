package FOOD.Appetizer;

public class FrenchFry implements Appetizer{

    private String name;
    private double price;


    public FrenchFry(){

        name = "French Fry";
        price = 100.0;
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
