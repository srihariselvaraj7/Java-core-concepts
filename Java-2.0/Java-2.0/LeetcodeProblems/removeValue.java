package LeetcodeProblems;

import java.util.*;
public class removeValue {
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int nums[]=new int[n];
            for(int i=0;i<nums.length;i++){
                nums[i]=sc.nextInt();
            }
            int val=sc.nextInt();
            for(int i=0;i<nums.length;i++){
                boolean flag=true;
                if(nums[i]==val){
                    flag=false;
                }
                if(flag==false){
                    nums[i]=-1;
                }
                if(nums[i]>=0){
                    System.out.print(nums[i]+" ");
                }
            }
        }
    }
