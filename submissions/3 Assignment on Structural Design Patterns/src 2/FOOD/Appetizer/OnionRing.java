package FOOD.Appetizer;

public class OnionRing implements Appetizer {

    private String name;
    private double price;

    public OnionRing(){

        name = "Onion Ring";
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
