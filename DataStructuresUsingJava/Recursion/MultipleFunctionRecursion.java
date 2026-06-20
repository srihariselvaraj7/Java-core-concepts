package Recursion;

public class MultipleFunctionRecursion {
    public static void main(String[] args) {
        int n=4;
        System.out.println(MultipleCalls(n));
    }
    public static int MultipleCalls(int num){
        if(num<=1)
            return num;
        return(MultipleCalls(num-1)+MultipleCalls(num-2));
    }
}
