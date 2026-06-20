package Recursion;

public class BacktrackingDemo1 {
    public static void main(String[] args) {
        int a=1;
        int b=5;
        MyBacktrack(a,b);
    }

    public static void MyBacktrack(int a,int b){
        if(a>b)
            return;
        MyBacktrack(a+1,b);
        System.out.print(a+" ");
    }
}
