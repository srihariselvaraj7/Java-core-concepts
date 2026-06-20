package PracticeCode;

import java.util.*;
public class lenDifference{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long nc=n;
        long a = 0;
        int len=0;
        long rev = 0;long sum=0;
        while(nc>0){
            rev=(rev*10)+nc%10;
            len++;
            nc/=10;
        }
        int i=0;
        while (n > 0) {
            if(i==len/2)
                break;
            a = n % 10;
            long s = 0;long diff=0;
            s = rev % 10;
            diff=(a>s) ? a-s : s-a;
            sum+=diff;
            rev=rev/10;
            n=n/10;
            i++;
        }
        System.out.println(sum);
        System.out.println("You Can!!!");
    }
}

