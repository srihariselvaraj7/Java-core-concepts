import java.util.*;
public class alterprime {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int counter=sc.nextInt();
        int start =2;
        while(counter!=0){
            boolean flag=true;
            for(int i=2;i<start;i++){
                if(start%i==0){
                    flag=false;
                    break;
                }
            }
            if(flag){
                System.out.println(start);
                counter--;
            }
            start++;
        }
        
    }
}
