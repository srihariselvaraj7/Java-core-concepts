package JavaCollections;//import java.lang.reflect.Array;
//import java.util.ArrayList;
//import java.util.Collection;
import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> nums=new ArrayList<>();
        for(int i=0;i<a;i++){
            nums.add(arr[i]);
        }

//        int index=sc.nextInt();
        //int n=nums.get(index);
//        int n=nums.remove(index);
        //System.out.println(n);


//        for(int i=0;i<a;i++){
//            int b=nums.get(i);
//            System.out.print(b+" ");
//        }

        Iterator <Integer> ite=nums.iterator();
        while(ite.hasNext()){
            int t=ite.next();
            if(t==0){
                ite.remove();
            }
        }
        for(int temp:nums){
            System.out.print(temp+" ");
        }
    }
}
