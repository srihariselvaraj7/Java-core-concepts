package PracticeCode;
import java.util.*;
public class pyramidPattern {
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            n=n*2-1;
            int l=n/2;
            int r=n/2;
            for(int i=0;i<=n/2;i++){
                for(int j=0;j<n;j++){
                    if(j>=l && j<=r){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
                l--;
                r++;
                System.out.println();
            }
        }
    }
