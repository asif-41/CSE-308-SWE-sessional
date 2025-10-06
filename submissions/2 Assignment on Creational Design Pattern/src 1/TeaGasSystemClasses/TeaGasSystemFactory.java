package TeaGasSystemClasses;

import TeaGasSystemClasses.Connection.Connection;
import TeaGasSystemClasses.Connection.ConnectionCreator;
import TeaGasSystemClasses.MicrocontrollerClasses.MicroContollerCreator;
import TeaGasSystemClasses.MicrocontrollerClasses.MicroController;
import TeaGasSystemClasses.WebServerClasses.WebServer;
import TeaGasSystemClasses.WebServerClasses.WebServerCreator;
import TeaGasSystemClasses.WeightMeasurerClasses.WeightMeasurer;
import TeaGasSystemClasses.WeightMeasurerClasses.WeightMeasurerFactory;

public class TeaGasSystemFactory {
    public static TeaGasSystem getTeaGasSystem(String Package, String ConnectionType, String Server){

        TeaGasSystem ret = null;

        MicroController microController = MicroContollerCreator.getMicroController(Package);
        WeightMeasurer weightMeasurer = WeightMeasurerFactory.getWeightMeasurer(Package);
        Connection connection = ConnectionCreator.getConnection(ConnectionType);
        WebServer server = WebServerCreator.getWebServer(Server);

        if(Package.equals("Silver") || Package.equals("Gold")){
            if(! (  ConnectionType.equals("Wifi") || ConnectionType.equals("SimCard")   ) ) return ret;
        }

        if(Package.equals("Gold")) ret = new GoldPackage(microController, weightMeasurer, connection, server);
        else if(Package.equals("Silver")) ret = new SilverPackage(microController, weightMeasurer, connection, server);
        else if(Package.equals("Platinum")) ret = new PlatinumPackage(microController, weightMeasurer, connection, server);
        else if(Package.equals("Diamond")) ret = new DiamondPackage(microController, weightMeasurer, connection, server);

        return ret;

    }
}
