package SortingAlgms;
import java.util.*;
public class SelectionSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int array[] = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        for(int i=0;i<=n-2;i++){
            int min=i;
            for(int j=i;j<=n-1;j++){
                if(array[j]<array[min])
                    min=j;
            }
            int temp=array[i];
            array[i]=array[min];
            array[min]=temp;
        }

        for(int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }
    }
}
