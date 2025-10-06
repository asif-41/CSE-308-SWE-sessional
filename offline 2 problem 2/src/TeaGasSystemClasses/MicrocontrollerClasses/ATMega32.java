package TeaGasSystemClasses.MicrocontrollerClasses;

public class ATMega32 implements MicroController {

    private String name;
    private String identification;
    private String storage;
    private String controller;
    private String display;

    public ATMega32(){
        name = "ATMega32";
        identification = "RFID";
        storage = "SD Card";
        controller = "2 Button";
        display = "LCD";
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
