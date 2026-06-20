import java.util.*;

public class reverseString {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();

        String[] strArr = str.split("\\s+");

        if(strArr.length%2==0){
            System.out.println(evenRev(strArr));
        }

    }

    static String evenRev(String[] strArr){
        StringBuilder s1=new StringBuilder();
        StringBuilder s2=new StringBuilder();
        for(int i=0;i<strArr.length;i++){
            if(i%2==0){
                s1.append(strArr[i]);
                s1.append(" ");
            }else{
                String temp="";
                for(int j=strArr[i].length()-1;j>=0;j--){
                    temp+=strArr[i].charAt(j);
                }
                s2.append(temp);
                s2.append(" ");
            }

        }
        s1.append(s2);
        return s1.toString();
    }
}

