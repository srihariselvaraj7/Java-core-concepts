package JavaCollections;

import java.util.*;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int a=sc.nextInt();
        int arr[]=new int[a];

        for(int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        Set<Integer> set=new HashSet<>();  //removes duplicate and give value in random order
        for(int i=0;i<a;i++) {
            set.add(arr[i]);
        }

//        Set<Integer> set=new TreeSet<>();  //removes duplicate and give value in sorted order
//        for(int i=0;i<a;i++) {
//            set.add(arr[i]);
//        }

        for(int n:set){
            System.out.print(n+" ");
        }
    }
}
