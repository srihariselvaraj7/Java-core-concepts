package Recursion;

public class SumOfDigits {
    public static void main(String[] args) {
        int num = 255;
        int sum=0;
        Mysum(num,sum);
    }

    public static void Mysum(int n,int sum) {
        if (n==0) {
            return;
        }
        int b = (n % 10);
        sum=sum+b;
        System.out.println(sum);
        n=n/10;
        Mysum(n,sum);
    }
}
