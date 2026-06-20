import java.util.*;
public class amstrongnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int numc=num;
        int count=0;int rem=0;
        int sum=0;
        while(num>0){
            count++;
            num=num/10;
        }
        num=numc;
        while(num>0){
            rem=num%10;
            sum+=Math.pow(rem,count);
            num=num/10;
            System.out.println(sum);
        }
        if(numc==sum){
            System.out.println(numc+" is a amstrong number");
        }
        else{
            System.out.println(numc+" is not a amstrong number");
        }
    }
}
