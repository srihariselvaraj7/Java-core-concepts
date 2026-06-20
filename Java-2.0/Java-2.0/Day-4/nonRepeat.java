import java.util.*;
public class nonRepeat {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            boolean flag=true;
            for(int j=0;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j) && i!=j){
                    flag=false;
                }
            }
            if(flag){
                System.out.println(str.charAt(i));
                break;
            }
        }
    }
}
