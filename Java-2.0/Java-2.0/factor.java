import java.util.*;
class main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int c=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                c++;
            }
        }
        int val=0;
        int arr[]=new int[c];
        for(int i=1;i<=n;i++){
            if(n%i==0){
                arr[val]=i;
                val++;
            }
        }
        for(int i=0;i<c;i++){
            System.out.println(arr[i]);
        }
    }
}

