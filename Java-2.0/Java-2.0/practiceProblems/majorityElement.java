package practiceProblems;

import java.util.*;
public class majorityElement {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        boolean flag=true;
        int count=1;
        int num=sc.nextInt();
        int arr[]=new int[num];
        int temp[]=new int[num];
        for(int i=0;i<num;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<num;i++){
            for(int j=i+1;j<num;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
                if(count>1){
                    flag=false;
                 }
            }
            if(flag==false){
                System.out.println(arr[i]+" is the majority element");
            }
            else{
                System.out.println("No majority element found"); 
            }
        }
    }
}
