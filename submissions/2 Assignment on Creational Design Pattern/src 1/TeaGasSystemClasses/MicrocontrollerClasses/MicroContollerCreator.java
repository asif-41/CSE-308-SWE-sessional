package TeaGasSystemClasses.MicrocontrollerClasses;

public class MicroContollerCreator {

    public static MicroController getMicroController(String packageName){

        MicroController ret = null;

        if(packageName.equals("Silver")) ret = new ATMega32();
        else if(packageName.equals("Gold")) ret = new ArduinoMega();
        else if(packageName.equals("Diamond") || packageName.equals("Platinum")) ret = new RaspberryPi();

        return ret;

    }
}
