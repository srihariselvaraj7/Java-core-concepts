import java.util.*;
public class divide {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        for(int num=1;num<=i;num++){
            if(num%3==0 && num%5==0){
                System.out.println(num+"-Welcome");
            }
            else if(num%3==0){
                System.out.println(num+"-Hi");
            }
            else if(num%5==0){
                System.out.println(num+"-Hello");
            }
            else System.out.println(i);
        }
    }
}
