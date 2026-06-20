package LeetcodeProblems;

import java.util.*;
public class removeDuplicate {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int count=0;
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            boolean f=true;
            for(int j=i+1;j<n;j++){
                if(arr[i]!=arr[j]){
                     f=false;
                }
            }
            if(!f){
                count++;
            }
        }
        int pos=0;
        int srr[]=new int[count];
        for(int i=0;i<n;i++){
            boolean flag=true;
            for(int j=i+1;j<n;j++){
                if(arr[i]!=arr[j]){
                    flag=false;
                }
            }
            if(flag){
                srr[pos]=arr[i];
                pos++;
            }
        } 
        System.out.print(srr[count]);
    }
}
