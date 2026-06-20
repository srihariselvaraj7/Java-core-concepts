package SearchingAlgms;

import java.util.*;
public class BinarySearchDescending {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int target=sc.nextInt();
        int arr[]=new int[10];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int ans=binarySearch(arr,target);
        System.out.println(ans);

    }

    static int binarySearch(int arr[],int target){

        int start=0;
        int end=arr.length-1;

        while(start<=end){
            int mid= start+(end-start)/2;

            if(target>arr[mid]){
                end=mid-1;
            }
            else if(target<arr[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}

