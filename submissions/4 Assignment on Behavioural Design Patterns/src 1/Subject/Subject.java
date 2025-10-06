package Subject;

import Server.Observer;

public interface Subject {

    boolean attach(Observer o);
    boolean detach(Observer o);
    void notifyObservers();


    String getName();
    void setName(String name);
    int getCount();
    void setCount(int count);
    double getPrice();
    void setPrice(double price);
}
