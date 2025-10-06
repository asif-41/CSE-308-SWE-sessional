import java.io.File;
import java.util.Scanner;

public class CalculateSum {

    public int getSum(File f){

        int sum = 0;

        try{
            Scanner sc = new Scanner(f);
            while(sc.hasNextInt()) sum += sc.nextInt();
        }catch (Exception e){

            System.out.println("Exception in Calculate sum class");
            System.out.println("Error -> " + e);
            System.out.println();
        }

        return sum;
    }

}
