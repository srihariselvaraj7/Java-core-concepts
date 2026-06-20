import java.util.*;
public class TheaterBooking {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows in theater:");
        int rows=sc.nextInt();
        System.out.println("Enter columns in theater:");
        int columns=sc.nextInt();
        int arr[][]=new int[rows][columns];
        while(true){
            System.out.println("Enter user Id:");
            int userId=sc.nextInt();
            System.out.println("Enter your seat row:");
            int seatrow=sc.nextInt();
            System.out.println("Enter your seat column:");
            int seatcolumn=sc.nextInt();
            if(arr[seatrow-1][seatcolumn-1]==0){
                arr[seatrow-1][seatcolumn-1]=userId;
            System.out.println("Your seat is booked");
            seatrow--;
            seatcolumn--;
            }
            else{
            System.out.println("Selected seat is not available..");
            }
        }
        
    }
}
