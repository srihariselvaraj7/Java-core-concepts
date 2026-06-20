package practiceProblems;
import java.util.*;
class Main{
    public int[] panda(int n){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[n];
        int c=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]%2==0){
                c++;
            }
        }
        int srr[]=new int[c];
        int pos=0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                srr[pos]=arr[i];
                pos++;
            }
         }

         return srr;
    }
}

public class classObjectDemo2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        
        Main obj=new Main();
        int arr[]=obj.panda(num);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
}
