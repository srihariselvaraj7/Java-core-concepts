package practiceProblems;

import java.util.*;

class FindChar{

    public void letters(char c){
        if(c=='A' || c=='E' || c=='I' || c=='O' || c=='U' || c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
            System.out.println(c+" is vowel");
        }
        else if(c>='A' && c<='Z' || c>='a' && c<='z'){
            System.out.println(c+" is consonant");
        }
    }

    public void digits(char c){
        if(c>='0' && c<='9'){
            System.out.println(c+" is digit");
        }
    }

    public void specialchars(char c){
        if(!Character.isLetterOrDigit(c)){
            System.out.println(c+" is special character");
        }
    }
}
public class methodsDemo {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the character: ");
        char ch=sc.next().charAt(0);
        FindChar obj=new FindChar();
        obj.letters(ch);
        obj.digits(ch);
        obj.specialchars(ch);
    }
}
