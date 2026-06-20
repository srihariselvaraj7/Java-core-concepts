package PracticeCode;
import java.util.*;

public class AscendAndDecend {

    public static void main(String[] args) {

        int[] x = {10,21,14,35,21,30,56,78,65};

        int[] result = new int[x.length];
        List<Integer> lst1 = new ArrayList() , lst2 = new ArrayList();

        //int x_len = 0;
        for(int i=0; i<x.length; i++) {
            if(x[i]%2==0) {
                lst1.add(x[i]);
            }else {
                lst2.add(x[i]);
            }
        }
        Integer[] temp_x = (Integer[])lst1.toArray() , temp_y = (Integer[])lst2.toArray();

        for(int x1 : temp_x) {
            System.out.println(x1);
        }
    }
}
