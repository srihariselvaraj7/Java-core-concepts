import java.util.*;
public class duplicateRemove {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String dup="";
        for(int i=0;i<str.length();i++){
            boolean flag=true;
            for(int j=0;j<dup.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    flag=false;
                }
            }
            if(flag){
                dup+=str.charAt(i);
            }
        }
        System.out.println(dup);
    }                                       
}

