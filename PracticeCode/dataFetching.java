package PracticeCode;

import java.util.*;
class dataFetching{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter data :");
        String data=sc.nextLine();
        String arr[][]=new String [4][3];
        for(int i=0;i<4;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextLine();
            }
        }
        for(int i=0;i<4;i++){
            boolean flag=false;
            for(int j=0;j<3;j++) {
                if (arr[i][j].equals(data)) {
                    flag = true;
                }
                if (flag == true) {
                    System.out.println(arr[i][j]);
                    break;
                }
            }
        }
    }
}
