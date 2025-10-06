package TeaGasSystemClasses.WeightMeasurerClasses;

public class WeightMeasurerFactory {

    public static WeightMeasurer getWeightMeasurer(String name){

        WeightMeasurer ret = null;

        if(name.equals("Silver") || name.equals("Diamond")) ret = new LoadSensor();
        else if(name.equals("Gold") || name.equals("Platinum")) ret = new WeightModule();

        return ret;

    }
}
