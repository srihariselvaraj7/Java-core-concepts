package vinsinfo;
public class largestNum {
        public static void main(String args[]){
            int arr[]={100,2,40,101,67,45,20,90};
            int max=Integer.MIN_VALUE;
            for(int i=0;i<arr.length;i++){
                if(arr[i]>max)
                    max=arr[i];
            }
            if(max%2==0)
                System.out.println(max+" is Even number");
            else
                System.out.println(max+" is Odd number");
        }
}
