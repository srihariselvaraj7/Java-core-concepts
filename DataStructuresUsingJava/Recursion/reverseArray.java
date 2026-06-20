package Recursion;
import java.util.*;

                            //array reversal using two pointers//

public class reverseArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int right=a-1;
        arrayReversal(a,arr,left,right);
        for(int i=0;i<a;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void arrayReversal(int a,int arr[],int left,int right){
        if(left>=a/2){
            return;
        }
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        arrayReversal(a,arr,left+1,right-1);
    }
}
