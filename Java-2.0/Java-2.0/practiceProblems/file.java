package practiceProblems;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class file {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("You want uppercase means enter 0\n You want lowercase means enter 1\n You want Digit means enter 2\nYou want Special char means enter 4" );
        int t=sc.nextInt();
        String temp="";
        System.out.println(t);
        try{
            for(int i=0;i<s.length();i++){
                char c=s.charAt(i);
                if(t==0&&Character.isUpperCase(c)){
                    temp+=c;
                }
                else if(t==1&&Character.isLowerCase(c)){
                    temp+=c;
                }
                else if(t==2&&Character.isDigit(c)){
                    temp+=c;
                }
                else if(t==4){
                    temp+=c;
                }
            }
        File f1=new File("C:\\Users\\Srihari Selvaraj\\javaDemo.txt");
        FileWriter f2=new FileWriter(f1);
        BufferedWriter b1=new BufferedWriter(f2);
        b1.write(temp);
        b1.close();
        f2.close();
        }
        catch(Exception e){
System.out.println(e);
        }
    }
}
