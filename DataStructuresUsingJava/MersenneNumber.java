import java.util.*;
public class MersenneNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i] + 1;
            isSquareRoot(num);
            if(isSquareRoot(num)){
                sum+=arr[i];
            }
        }
        System.out.println(sum);
    }

    public static boolean isSquareRoot(int k){
        int i=0;
        while(true) {
            if (Math.pow(2,i) > k) {
                return false;
            }else if(Math.pow(2,i)==k){
                return true;
            }
            i++;
        }
    }
}
