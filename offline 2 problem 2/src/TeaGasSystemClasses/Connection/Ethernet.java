package TeaGasSystemClasses.Connection;

public class Ethernet implements Connection{

    String name;

    public Ethernet(){
        name = "Ethernet";
    }

    public String getName() {
        return name;
    }
}
