package FOOD.Drink;

public class Coffee implements Drink {

    private String name;
    private double price;


    public Coffee(){

        name = "Coffee";
        price = 150.0;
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
