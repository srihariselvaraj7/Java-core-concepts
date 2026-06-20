import java.util.*;
public class alterDiamond {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int m=num/2;
        int start=m,end=m;
        for(int i=0;i<num;i++){
            for(int j=0;j<num;j++){
                if(j>=start && j<=end && (j-start)%2==0){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            if(i<m){
                start--;
                end++;
            }
            else{
                start++;
                end--;
            }
            System.out.println();
        }
    }
}
