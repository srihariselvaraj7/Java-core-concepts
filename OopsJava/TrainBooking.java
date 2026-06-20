import java.util.*;
public class TrainBooking {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Please Enter Your Name: ");
        String passenger=sc.nextLine();
        System.out.println("Indian Railways Welcomes You "+passenger);

        char option=' ';
        while(option!='E') {
            System.out.println("Please choose an option");
            System.out.println("A) Book a ticket\n" + "B)Cancel a ticket\n" +
                    "C)View all available trains\n" + "D)Payment\n" + "E)Exit");
            option = sc.next().charAt(0);

            switch(option){
                case 'A':
                    BookTicket();
                    break;
                case 'B':
                    CancelTicket();
                    break;
                case 'C':
                    availableTrains();
                    break;
                case 'D':
                    Payment();
                    break;
                case 'E':
                    System.out.println("You Are Exiting Indian Railways...");
                    break;
                default:
                    System.out.println("Invalid input,Please try again");
            }
        }
        System.out.println("Thank You,Come Again!!");
    }

    public static void BookTicket(){

    }

    public static void CancelTicket(){

    }

    public static void availableTrains(){

    }

    public static void Payment(){

    }
}


/*Booking a Ticket:

        "Enter your name: "
        "Enter the source station: "
        "Enter the destination station: "
        "Enter the date of travel (yyyy-mm-dd): "
        "Enter the class of travel (e.g., Sleeper, AC, First Class): "
        "Enter the number of passengers: "
        "Do you want to proceed with payment? (yes/no)"
Cancelling a Ticket:

        "Enter the booking reference number: "
        "Enter your name: "
        "Are you sure you want to cancel the ticket? (yes/no)"
View Available Trains:

        "Enter the source station: "
        "Enter the destination station: "
        "Enter the date of travel (yyyy-mm-dd): "
        "Searching for available trains..."
Payment:

        "Enter your payment details (Card Number, Expiry Date, CVV): "
        "Payment successful! Your ticket has been booked."
        "Booking reference number: [unique reference]"
Error Handling:

        "Invalid input. Please try again."
        "No trains available for the selected route and date."
        "Booking reference number not found. Please check again."*/