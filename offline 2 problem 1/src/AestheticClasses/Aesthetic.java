package AestheticClasses;

public interface Aesthetic {

    String getFont();

    default public String getStyle(){
        String ret = "Normal";
        return ret;
    }

    default public String getColor(){
        String ret = "Blue";
        return ret;
    }
}
