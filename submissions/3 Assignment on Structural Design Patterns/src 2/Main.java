import Decorator.BeefPizzaWithFrenchFryDecorator;
import Decorator.VegPizzaFrenchFryCoke;
import Decorator.VegPizzaOnionRingCoffee;
import Decorator.VegPizzaWithOnionRings;
import FOOD.Pizza.BeefPizza;
import FOOD.Pizza.Pizza;
import FOOD.Pizza.VegPizza;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Pizza pizza = null;

        while(true){

            System.out.println("Menu:");
            System.out.println("1. Beef Pizza");
            System.out.println("2. Beef Pizza with French Fry");
            System.out.println("3. Veg Pizza with Onion Ring");
            System.out.println("4. Veg Pizza with French Fry with Coke");
            System.out.println("5. Veg Pizza with Onion Ring with Coffee");
            System.out.println("\n");

            int inp = sc.nextInt();

            if(inp == 1) pizza = new BeefPizza();
            else if(inp == 2) pizza = new BeefPizzaWithFrenchFryDecorator(new BeefPizza());
            else if(inp == 3) pizza = new VegPizzaWithOnionRings(new VegPizza());
            else if(inp == 4) pizza = new VegPizzaFrenchFryCoke(new VegPizza());
            else if(inp == 5) pizza = new VegPizzaOnionRingCoffee(new VegPizza());

            System.out.println("Food name: " + pizza.getName());
            System.out.println("Food price: " + pizza.getPrice());
            System.out.println("\n");
        }
    }
}
