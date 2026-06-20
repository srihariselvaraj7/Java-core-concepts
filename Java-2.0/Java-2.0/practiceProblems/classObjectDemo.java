//Write a Java program to Create an array of objects

package practiceProblems;

import java.util.*;

class Demo{
    public int A(int n){
        int z=0;
        while(n>0){
            int b=n%10;
            z=(z*10)+b;
            n=n/10;
        }
        return z;    
    }
 }

public class classObjectDemo {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        
        Demo obj=new Demo();
        int res=obj.A(num);

        System.out.println(res);
    }
}
