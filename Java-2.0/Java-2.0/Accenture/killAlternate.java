package Accenture;

import java.util.*;
public class killAlternate {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int pow=1;
        while(pow<=num){
            pow=pow*2;
        }
        pow=pow/2;
        int res=(num-pow)*2+1;
        System.out.println(res);
    }
}
