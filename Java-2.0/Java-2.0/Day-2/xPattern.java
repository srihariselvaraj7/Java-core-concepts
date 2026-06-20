import java.util.*;
public class xPattern {
    public static void main(String at[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        for(int i=0;i<num;i++){
            for(int j=0;j<num;j++){
                if(i==j  || (i+j)==(num-1)){  //check i,j are equal and sum of i and j equal to last digit-1
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
