package Recursion;

public class FunctionalDemo1 {
    public static void main(String[] args) {
        int f=3;
        System.out.println(MyFunctional(f));
    }
    public static int MyFunctional(int f){
        if(f==0){
            return 0;
        }
        return f+(MyFunctional(f-1));
    }
}

