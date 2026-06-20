package LeetcodeProblems;

import java.util.*;
public class twoSum {
     public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
             for(int j=i+1;j<n;j++){
                 if((nums[i]+nums[j])==target){
                    System.out.println("["+i+","+j+"]");
                    return;
                }
            }
        }
     }      
}

