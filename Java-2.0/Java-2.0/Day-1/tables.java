import java.util.*;
class tables{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();  //10
        int num2=sc.nextInt();
        int i=1;  
        while(i<=num1){
            System.out.println(i*num2);
            i++;
        }
    }
}