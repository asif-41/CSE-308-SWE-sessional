package AestheticClasses;

public class AestheticFactory {

    public static Aesthetic getAesthetic(String filename){

        String[] temp = filename.split("\\.");
        int len = temp.length;

        Aesthetic ret = null;

        if(temp[len-1].equals("c")) ret = new CAesthetic();
        else if(temp[len-1].equals("cpp")) ret = new CPPAesthetic();
        else if(temp[len-1].equals("py")) ret = new PYAesthetic();

        return ret;
    }

}
