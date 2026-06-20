import java.util.*;
public class vehicleParking {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int space=20;
    int arr[]=new int[space];
    while(true){
        System.out.println("Enter parking or exit:");
        String park=sc.nextLine();
        if(park.equals("parking")){
            System.out.println("Enter vehicle number:");
            int vehiclenumber=sc.nextInt();
            System.out.println("Enter your slot number for parking:");
            int allocnumber=sc.nextInt();
            if(arr[allocnumber-1]==0){
               arr[allocnumber-1]=vehiclenumber;
               System.out.println("Your vehicle is parked..");
               space--;
            }
            else{
                System.out.println("Sorry!..slot is already allocated");
            }
        }
        else if(park.equals("exit")){
            System.out.println("Enter vehicle number:");
            int vehiclenumber=sc.nextInt();
            for(int i=0;i<space;i++){
                if(arr[i]==vehiclenumber){
                    arr[i]=0;
                    System.out.println("Vehicle exit..");
                    break;
                }
            }
        }
    } 
}
}