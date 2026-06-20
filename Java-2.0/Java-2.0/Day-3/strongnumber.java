import java.util.*;
public class strongnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int rem=0;int fact=1;int sum=0;
        int temp=num;
        while(num>0){
            rem=num%10;
            fact=1;
            for(int i=1;i<=rem;i++){
                fact=fact*i; 
            }
            sum+=fact;
            num=num/10;
            System.out.println(sum);
        }
        if(temp==sum){
            System.out.println(sum+" is a strong number");
        }
        else{
            System.out.println(sum+" is not a strong number"); 
        }
    }
}
