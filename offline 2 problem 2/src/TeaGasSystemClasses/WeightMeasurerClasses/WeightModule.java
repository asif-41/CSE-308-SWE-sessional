package TeaGasSystemClasses.WeightMeasurerClasses;

public class WeightModule implements WeightMeasurer{

    String name;

    public WeightModule(){
        name = "Weight module";
    }

    @Override
    public String getName() {
        return name;
    }
}
