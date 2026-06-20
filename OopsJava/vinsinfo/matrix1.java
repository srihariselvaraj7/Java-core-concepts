package vinsinfo;
import java.util.*;
public class matrix1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[][] arr=new int[4][4];
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                arr[i][j]=sc.nextInt();
            }
            Arrays.sort(arr[i]);
        }

        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
