import java.util.*;
public class strcheck {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String str2=sc.nextLine();
        String str3=str1.substring(str1.length()-2,str1.length());
        String str4=str2.substring(str2.length()-2,str2.length());
            if(str3.equals(str4)){
                System.out.println("Same");
            }
            else{
                System.out.println("Not same");
            }
        }
    }
