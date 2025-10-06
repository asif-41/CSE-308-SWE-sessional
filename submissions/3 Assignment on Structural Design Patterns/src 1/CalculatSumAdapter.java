import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class CalculatSumAdapter {

    CalculateSum calculateSum;

    public CalculatSumAdapter(){

        calculateSum = new CalculateSum();
    }

    public int getSum(File f, String dataType){

        if(dataType.equals("Integer")) return calculateSum.getSum(f);
        else if(dataType.equals("Ascii")) return asciiSum(f);
        else return 0;
    }

    private int asciiSum(File f){

        int sum = 0;

        try{
            ArrayList data = new ArrayList<String>();

            Scanner sc = new Scanner(f);
            while(sc.hasNextLine()){

                String[] temp = sc.nextLine().split(" ");
                for(Object x : temp) data.add(x);
            }

            for(Object x : data){

                String xx = (String) x;
                for(int i=0; i<xx.length(); i++) sum += xx.charAt(i);

            }









        }catch (Exception e){

            System.out.println("Exception in Calculate sum adapter class");
            System.out.println("Error -> " + e);
            System.out.println();
        }

        return sum;
    }

}
