package TeaGasSystemClasses.WebServerClasses;

public class Laravel implements WebServer{

    String name;

    public Laravel(){
        name = "Laravel";
    }

    public String getName() {
        return name;
    }
}
