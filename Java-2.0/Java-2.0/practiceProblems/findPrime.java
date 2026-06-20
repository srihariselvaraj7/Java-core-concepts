package practiceProblems;

import java.util.*;
public class findPrime{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        int i=2;long a=0;
        long c=0;
        while(n>0){
            i=2;
            a=n%10;
            n=n/10;
            boolean flag=true;
            if(a<2) flag=false;
            while(i<a){
                if(a%i==0){
                    flag=false;
                    break;
                }
                i++;
            }
            if(flag)
                System.out.print(a+" ");
        }
    }
}
