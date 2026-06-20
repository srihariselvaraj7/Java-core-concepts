package practiceProblems;

import java.util.*;
public class numDivide {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long num=n;
        long b=0;long rev=0;
        while(n>0){
            b=n%10;
            rev=(rev*10)+b;
            n=n/10;
        }
        long l=0;
        while(rev>0){
            l=rev%10;
            if(num%l==0){
                System.out.println(l);
                break;
            }
            else{
                System.out.println(-1);
            }
            rev=rev/10;
        }
    }
}
