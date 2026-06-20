package Recursion;
import java.util.*;
public class Demo1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int c=0;
        Myfunction(a,c);
    }

    public static void Myfunction(int a, int c){
        if(c == a){
            return;
        }
        System.out.print(c+" ");
        c++;
        Myfunction(a , c);
    }
}
