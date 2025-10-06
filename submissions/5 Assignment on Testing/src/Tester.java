import org.junit.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;


public class Tester {

    void print(ArrayList a, ArrayList b){

        System.out.println("Size " + a.size() + "\n");

        System.out.println("Before sorting");
        for (int i=0; i<a.size(); i++) System.out.print((int)a.get(i) + " ");

        System.out.println("\n");

        System.out.println("After sorting");
        for (int i=0; i<b.size(); i++) System.out.print((int)b.get(i) + " ");

    }




    @Test
    public void infiniteRecursion(){

        Random r = new Random();
        int size = 2;

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(r.nextInt());


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());

        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void largeList(){

        int size = 50000000;

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(size - i);


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());

        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            if( (int) numbers.get(i) != (int) sortedNumbers.get(size-i-1) ){
                y = false;
                break;
            }
        }
        assertEquals(x, y);

        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void descendingOrder(){

        Random r = new Random();
        int size = Math.max(0, r.nextInt(50000));

        ArrayList numbers = new ArrayList<Integer>();

        int cur = r.nextInt(50000);
        numbers.add(cur);

        for(int i=1; i<size; i++) {
            cur = cur - r.nextInt(10);
            numbers.add(cur);
        }


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void ascendingOrder(){

        Random r = new Random();
        int size = Math.max(0, r.nextInt(50000));

        ArrayList numbers = new ArrayList<Integer>();

        int cur = r.nextInt(100);
        numbers.add(cur);

        for(int i=1; i<size; i++) {
            cur = cur + r.nextInt(10);
            numbers.add(cur);
        }


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void equalNumber(){

        Random r = new Random();
        int size = Math.max(0, r.nextInt(50000));

        int cons = r.nextInt();

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(cons);


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        if(Collections.frequency(numbers, numbers.get(0)) != Collections.frequency(sortedNumbers, numbers.get(0)))
            y = false;
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void randomNumber(){

        Random r = new Random();
        int size = Math.max(0, r.nextInt(50000));

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(r.nextInt());


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void randomSize(){

        Random r = new Random();
        int size = Math.max(0, r.nextInt(50000));

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(r.nextInt());


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void oneNumber(){

        Random r = new Random();
        int size = 1;

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(r.nextInt());


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        if(Collections.frequency(numbers, numbers.get(0)) != Collections.frequency(sortedNumbers, numbers.get(0)))
            y = false;
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void twoNumbers(){

        Random r = new Random();
        int size = 2;

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(r.nextInt());


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }
        assertEquals(x, y);
    }

    @Test
    public void blankList(){

        Random r = new Random();
        int size = r.nextInt(1);

        ArrayList numbers = new ArrayList<Integer>();
        for(int i=0; i<size; i++) numbers.add(r.nextInt());


        ArrayList sortedNumbers = Sorter.sortArray(numbers);

        boolean x = true;
        boolean y = (sortedNumbers.size() == numbers.size());


        assertEquals(x, y);

        //ALTER CHECK
        for(int i=0; i<numbers.size(); i++){

            int k = (int) numbers.get(i);

            if(Collections.frequency(numbers, k) != Collections.frequency(sortedNumbers, k)){
                y = false;
                break;
            }
        }
        assertEquals(x, y);


        //sorted check
        for(int i=0; i<sortedNumbers.size()-1; i++){

            int a = (int) sortedNumbers.get(i);
            int b = (int) sortedNumbers.get(i+1);

            if(a > b) {
                y = false;
                break;
            }
        }

        assertEquals(x, y);
    }

}
