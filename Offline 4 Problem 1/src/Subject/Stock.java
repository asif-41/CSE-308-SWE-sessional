package Subject;

import Server.Observer;

import java.util.ArrayList;

public class Stock implements Subject {

    private String name;
    private int count;
    private double price;

    ArrayList<Observer> observers;

    public Stock(String name, int count, double price) {
        this.name = name;
        this.count = count;
        this.price = price;

        observers = new ArrayList<Observer>();
    }

    public boolean attach(Observer o){

        if(count == 0) return false;

        int index = observers.indexOf(o);
        if(index != -1) return false;

        setCount(count - 1);
        observers.add(o);
        o.getSubjects().add(this);

        return true;
    }

    public boolean detach(Observer o){

        int index = observers.indexOf(o);
        if(index == -1) return false;

        observers.remove(o);
        o.getSubjects().remove(this);
        setCount(count + 1);

        return true;
    }

    public void notifyObservers(){

        String send = "Stock state of " + name + " has been changed\n";
        send += toString();

        for(Observer x : observers) x.sendUpdate(send);
    }

    @Override
    public String toString() {

        String send = "";

        send += "Name: " + name + "\t";
        send += "Count: " + count + "\t";
        send += "Price: " + price + "\t";

        return send;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        notifyObservers();
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
        notifyObservers();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        notifyObservers();
    }
}
