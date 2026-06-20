package Recursion;

import java.util.*;
public class Demo2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int a=sc.nextInt();
        int i=sc.nextInt();
        MyName(a,i,s);
    }

    public static void  MyName(int a,int i,String s) {
        if(i>a){
            return;
        }
        i++;
        System.out.println(s);
        MyName(a,i,s);
    }
}
