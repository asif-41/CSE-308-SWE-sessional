package TeaGasSystemClasses.MicrocontrollerClasses;

import TeaGasSystemClasses.Connection.Connection;

public class ArduinoMega implements MicroController{

    private String name;
    private String identification;
    private String storage;
    private String controller;
    private String display;

    public ArduinoMega(){
        name = "Arduino Mega";
        identification = "RFID";
        storage = "SD Card";
        controller = "2 Button";
        display = "LED";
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
