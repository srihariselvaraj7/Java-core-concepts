package Recursion;

public class reverseRecurssion {

    public static void main(String args[]){
        String str="APPLE";
        String res= Reverse(str);
        System.out.println(res);
    }

    public static String Reverse(String str){
        if(str.length()<=1)
            return str;
        return Reverse(str.substring(1))+str.charAt(0);
    }
}
