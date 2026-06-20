package PracticeCode;

import java.util.*;
public class moveZero {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
//        int count=0;
//        for(int j=0;j<n;j++){
//            if(arr[j]>0){
//                count++;
//            }
//        }
//        int result=0;
//        int nz[]=new int[count];
//        for(int j=0;j<n;j++){
//            if(arr[j]>0){
//                nz[result]=arr[j];
//                result++;
//            }
//        }
//        for(int j=0;j<nz.length;j++){
//            System.out.print(nz[j]+" ");
//        }
//        int c=0;
//        for(int i=0;i<n;i++){
//            if(arr[i]<=0){
//                c++;
//            }
//        }
//        int zero[]=new int[c];
//        int res=0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]<=0){
//                zero[res]=arr[i];
//                res++;
//            }
//        }
//        for(int i=0;i<zero.length;i++){
//            System.out.print(zero[i]+" ");
//        }
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                System.out.print(arr[i]+" ");
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]<=0){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
