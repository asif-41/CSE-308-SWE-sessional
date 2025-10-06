package TeaGasSystemClasses.MicrocontrollerClasses;

import TeaGasSystemClasses.Connection.Connection;

public class RaspberryPi implements MicroController{

    private String name;
    private String identification;
    private String storage;
    private String controller;
    private String display;

    public RaspberryPi(){
        name = "Raspberry Pi";
        identification = "NFC";
        storage = "External Storage";
        controller = "Built-in";
        display = "Touch Screen";
    }

    public String getName() {
        return name;
    }

    public String getIdentification() {
        return identification;
    }

    public String getStorage() {
        return storage;
    }

    public String getController() {
        return controller;
    }

    public String getDisplay() {
        return display;
    }


}
