import java.util.ArrayList;

public class Sorter {

    private static void sortRec(int[] array, int l, int r){

        if(l == r || l > r) return ;
        else if(l == r-1){
            if(array[l] > array[r]){
                int temp = array[l];
                array[l] = array[r];
                array[r] = temp;
            }
            return ;
        }
        else{
            int m = (l + r) / 2;

            sortRec(array, l, m);
            sortRec(array, m+1, r);

            int[] temp1 = new int[m-l+1];
            int[] temp2 = new int[r-m];

            for(int i=l, j=0; i<=m; i++, j++) temp1[j] = array[i];
            for(int i=m+1, j=0; i<=r; i++, j++) temp2[j] = array[i];

            int i1 = 0;
            int i2 = 0;
            int k = l;

            while(i1<temp1.length || i2<temp2.length){

                if(i1<temp1.length && i2<temp2.length){
                    if(temp1[i1] <= temp2[i2]) array[k++] = temp1[i1++];
                    else array[k++] = temp2[i2++];
                }
                else if(i1<temp1.length) array[k++] = temp1[i1++];
                else array[k++] = temp2[i2++];
            }
        }
    }

    public static ArrayList sortArray(ArrayList list){

        int[] newArray = new int[list.size()];
        for(int i=0; i<list.size(); i++) newArray[i] = (int) list.get(i);

        sortRec(newArray, 0, newArray.length-1);

        ArrayList ret = new ArrayList<Integer>();
        for(int i=0; i<newArray.length; i++) ret.add(newArray[i]);

        return ret;
    }

}
