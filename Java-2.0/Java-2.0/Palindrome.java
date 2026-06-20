import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        String str="";
        for(int i=s.length()-1;i>=0;i--){
            char c=s.charAt(i);
            str+=c;
        }
        if(s.equals(str)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
