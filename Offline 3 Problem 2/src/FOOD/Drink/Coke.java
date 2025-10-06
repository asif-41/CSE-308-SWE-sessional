package FOOD.Drink;

public class Coke implements Drink {

    private String name;
    private double price;


    public Coke(){

        name = "Coke";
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
