package SortingAlgms;

public class InsertionSort {
    public static void main(String args[]) {
        int nums[] = {5, 8, 2, 4, 3, 9};
        for (int i = 1; i < nums.length; i++) {
            for (int j = i; j >0; j--) {
                if (nums[j] < nums[j - 1]) {
                    swap(nums,j, j - 1);
                }
            }
        }

        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }

    static void swap(int[] nums,int n1,int n2){
        int temp=nums[n1];
        nums[n1]=nums[n2];
        nums[n2]=temp;
    }
}

