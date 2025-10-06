import java.io.File;

public class Main {

    public static void main(String[] args) {


        CalculatSumAdapter adapter = new CalculatSumAdapter();

        System.out.println(adapter.getSum(new File("src/test.txt") , "Ascii"));

    }
}
