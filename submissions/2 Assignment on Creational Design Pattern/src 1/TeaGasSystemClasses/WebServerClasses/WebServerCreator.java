package TeaGasSystemClasses.WebServerClasses;

public class WebServerCreator {

    public static WebServer getWebServer(String Server){

        WebServer ret = null;

        if(Server.equals("Django")) ret = new Django();
        else if(Server.equals("Laravel")) ret = new Laravel();
        else if(Server.equals("Spring")) ret = new Spring();

        return ret;
    }
}
