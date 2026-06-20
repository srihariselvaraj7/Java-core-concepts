package PracticeCode;

import java.util.*;
public class minIndexString {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        boolean flag=false;
        int a=sc.nextInt();
        String l1[]=new String[a];
        for(int i=0;i<a;i++){
            l1[i]=sc.nextLine();
        }
        sc.nextLine();
        int b=sc.nextInt();
        String l2[]=new String[b];
        for(int i=0;i<a;i++){
            l2[i]=sc.nextLine();
        }
        for(int i=0;i<a;i++) {
            for (int j = 0; j < b; j++) {
                if (l1[i].equals(l2[j])) {
                    flag = true;
                }
            }
        }
    }
}
