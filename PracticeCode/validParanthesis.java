package PracticeCode;
import java.util.*;
public class validParanthesis {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int open=0,count=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='(')
                open++;
            else{
                if(open!=0){
                    count+=2;
//                    open--;
                }
            }
        }
        System.out.println(count);
    }
}
