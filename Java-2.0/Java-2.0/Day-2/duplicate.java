import java.util.*;
public class duplicate {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int arr[]=new int[num];
        for(int i=0;i<num;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<num;i++){
            for(int j=i+1;j<num;j++){
                if(arr[i]==arr[j]){
                    arr[j]=0;
                    
                }
            }
        }
        for(int i=0;i<num;i++){
            if(arr[i]!=0){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
