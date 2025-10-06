package TeaGasSystemClasses;

import TeaGasSystemClasses.Connection.Connection;
import TeaGasSystemClasses.MicrocontrollerClasses.MicroController;
import TeaGasSystemClasses.WebServerClasses.WebServer;
import TeaGasSystemClasses.WeightMeasurerClasses.WeightMeasurer;

public interface TeaGasSystem {

    String getName();
    MicroController getMicroController();
    WeightMeasurer getWeightMeasurer();
    WebServer getWebServer();
    Connection getConnection();

}
