package SortingAlgms;

import java.util.Arrays;

public class MergeSort {
    public static void main(String args[]){
        int[] array = {5,2,8,9,10,56,9};
        array=divideConqure(array);
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }

    public static int[] divideConqure(int[] arr){
        if(arr.length == 1)
            return arr;

        int mid=arr.length/2;
        int[] left=divideConqure(Arrays.copyOfRange(arr,0,mid));
        int[] right=divideConqure(Arrays.copyOfRange(arr,mid,arr.length));

        return mergeSort(left,right);
    }

    public static int[] mergeSort(int[] left,int[] right){
        int i=0,j=0,k=0;
        int[] sorted=new int[left.length+right.length];
        while(i<left.length && j<right.length){
            if(left[i]<right[j]) {
                sorted[k] = left[i];
                i++;
                k++;
            }else{
                sorted[k] = right[j];
                j++;
                k++;
            }
        }

        while(i<left.length){
            sorted[k]=left[i];
            i++;
            k++;
        }
        while(j<right.length){
            sorted[k]=right[j];
            j++;
            k++;
        }

        return sorted;
    }
}
