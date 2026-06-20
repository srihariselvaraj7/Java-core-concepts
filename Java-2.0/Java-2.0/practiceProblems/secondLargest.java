package practiceProblems;

import java.util.*;
public class secondLargest {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int arr[]=new int [a];
        int first=arr[0];
        int second=0;
        for(int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<a;i++){
            if(first<arr[i]){
                second=arr[i];
                first=arr[i+1];
            }
        }
        System.out.println("Second largest number is: "+second);
    }
}
