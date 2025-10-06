package TeaGasSystemClasses.WeightMeasurerClasses;

public class LoadSensor implements WeightMeasurer {

    String name;

    public LoadSensor(){
        name = "Load Sensor";
    }

    @Override
    public String getName() {
        return name;
    }
}
