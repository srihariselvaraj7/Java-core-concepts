package Recursion;

//import java.util.*;
//public class factorial {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        int fact=1;
//        int rec=1;
//        int i=sc.nextInt();
//        MyFactorial(fact,rec,i);
//    }
//
//    public static void MyFactorial(int fact,int rec, int i){
//       if(rec==i+1)
//           return;
//       fact=fact*rec;
//       System.out.print(fact+" ");
//       rec++;
//       MyFactorial(fact,rec,i);
//    }
//}

                            //functional method factorial//

public class factorial{
    public static void main(String[] args) {
        int i=3;
        System.out.println(Myfunction(i));
    }
    public static int Myfunction(int i){
        if(i==0)
            return 1;
        return i*Myfunction(i-1);
    }
}