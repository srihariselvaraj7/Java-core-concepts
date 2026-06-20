//same method name but different parameters

import java.util.*;
public class OverloadingDemo {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        double num3=sc.nextDouble();
        Addition ad=new Addition();
        int res=ad.sum(num1,num2);
        double sum=ad.sum(num3,num2);

        System.out.println(res);
        System.out.println(sum);
    }
}

class Addition{

    public int sum(int n1,int n2){
        int r=n1+n2;
        return r;
    }

    public double sum(double x,int y){
        double t=x+y;
        return t;
    }
}
