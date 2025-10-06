package TeaGasSystemClasses.Connection;

public class ConnectionCreator {

    public static Connection getConnection(String connection){

        Connection ret = null;

        if(connection.equals("Wifi")) ret = new Wifi();
        else if(connection.equals("Ethernet")) ret = new Ethernet();
        else if(connection.equals("SimCard")) ret = new Sim();

        return ret;
    }
}
