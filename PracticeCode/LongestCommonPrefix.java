import java.util.*;
public class LongestCommonPrefix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String arr[]=new String[3];
        for(int i=0;i<3;i++){
            arr[i]=sc.next();
        }
        System.out.println(Lcm(arr));
    }
    public static String Lcm(String arr[]){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i].length()<min){
                min=arr[i].length();
            }
        }

        StringBuilder st=new StringBuilder("");
        for(int i=0;i<min;i++){
            char ch1=arr[0].charAt(i);
            for(int j=1;j<arr.length;j++){
                char ch2=arr[j].charAt(i);
                if(ch1!=ch2){
                    return st.toString();
                }
            }
            st=st.append(ch1);
        }
        return st.toString();
    }
}
