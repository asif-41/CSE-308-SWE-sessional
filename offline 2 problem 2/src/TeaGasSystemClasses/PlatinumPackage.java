package TeaGasSystemClasses;

import TeaGasSystemClasses.Connection.Connection;
import TeaGasSystemClasses.MicrocontrollerClasses.MicroController;
import TeaGasSystemClasses.WebServerClasses.WebServer;
import TeaGasSystemClasses.WeightMeasurerClasses.WeightMeasurer;

public class PlatinumPackage implements TeaGasSystem {

    private String name;
    private MicroController microController;
    private WeightMeasurer weightMeasurer;
    private Connection connection;
    private WebServer webServer;

    public PlatinumPackage(MicroController microController, WeightMeasurer weightMeasurer, Connection connection, WebServer webServer){
        name = "Platinum package";
        this.microController = microController;
        this.weightMeasurer = weightMeasurer;
        this.webServer = webServer;
        this.connection = connection;
    }

    public String getName() {
        return name;
    }

    @Override
    public MicroController getMicroController() {
        return microController;
    }

    @Override
    public WeightMeasurer getWeightMeasurer() {
        return weightMeasurer;
    }

    @Override
    public Connection getConnection() {
        return connection;
    }

    public WebServer getWebServer() {
        return webServer;
    }
}
