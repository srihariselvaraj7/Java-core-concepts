import java.util.*;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter User Name: ");
        String name=sc.nextLine();
        System.out.println("Enter Account Number: ");
        String accNo=sc.nextLine();

        Banks bank = new Banks(name,accNo);
        bank.ShowServices();
    }
}

class Banks {
    String userName;
    String accNumber;

    Banks(String userName, String accNumber){
        this.userName=userName;
        this.accNumber=accNumber;
    }

    int balance;

    void deposit(int amount){
        if(amount > 0)
            balance+=amount;
        System.out.println("Your amount "+amount+" is credited.Your balance is "+balance);
    }
    void withdraw(int amount){
        if(amount > 0)
            balance-=amount;
        System.out.println("Your amount "+amount+" is debited.Your balance is "+balance);
    }

    void ShowServices(){
        char option='\0';
        Scanner sc=new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("Welcome "+userName);
        System.out.println("Your Account Number "+accNumber);
        System.out.println("\n");
        System.out.println("A-Deposit");
        System.out.println("B-Withdrawal");
        System.out.println("C-Exit");
        System.out.println("==========================================");


        do{
            System.out.println("Enter a Character A-C");
            option=sc.next().charAt(0);
            System.out.println();

            switch(option){

                case 'A':
                    System.out.println("Enter amount to deposit:");
                    int deposit_amt = sc.nextInt();
                    deposit(deposit_amt);
                    System.out.println("==========================================");
                    break;

                case 'B':
                    System.out.println("Enter amount to withdrwal:");
                    int withdraw_amt = sc.nextInt();
                    withdraw(withdraw_amt);
                    System.out.println("==========================================");
                    break;

                case 'C':
                    System.out.println("*******************************************");
                    break;

                default:
                    System.out.println("Invalid option.please enter again");
                    break;
            }

        }while(option!='C');

        System.out.println("Thank you "+userName+" for using our services!");
    }
}