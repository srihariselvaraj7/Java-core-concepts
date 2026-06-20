package Recursion;

public class ParameterizedDemo1 {
    public static void main(String[] args) {
        int a=3,b=0;;
        MyPara(a,b);
    }
    public static void MyPara(int a,int b){
        if(a<1){
            System.out.println(b);
            return;
        }
        MyPara(a-1,b+a);
    }
}
