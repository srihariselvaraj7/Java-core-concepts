import java.util.*;
public class yPattern {
public static void main(String at[]){
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    for(int i=0;i<num;i++){
        for(int j=0;j<num;j++){
            if(i==j && i<=(num/2) || (i+j)==(num-1)){  /*check i,j are equal and i<= midpoint(num/2)
                                                        or sum of i and j equal to last digit-1*/ 
                System.out.print("#");
            }
            else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}   
}

