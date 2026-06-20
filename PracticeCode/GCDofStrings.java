package PracticeCode;

import java.util.*;
public class GCDofStrings {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1=sc.next();
        String str2=sc.next();
        boolean flag=false;
        for(int i=0;i<str1.length();i++){
            for(int j=0;j<str2.length();j++){
                if(str1.charAt(i)==str2.charAt(j)){
                    flag=true;
                }
            }
            if(flag){
//               String temp=Character.toString(str1.charAt(i));
               System.out.print("You Can...");
            }
        }
    }
}
