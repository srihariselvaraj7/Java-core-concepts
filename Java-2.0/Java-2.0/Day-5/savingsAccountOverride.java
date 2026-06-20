
                                    //METHOD OVERRIDING//
import java.util.*;
class bankAccount {

    int balance=1000;

    public void deposit(int amount){
        balance=balance+amount;
        System.out.println("Your current savings is "+balance);
    }

    public void withdraw(int withdrawMoney){
            balance=balance-withdrawMoney;
    }
}

class savingsAccountOverride extends bankAccount{

    int balance=1000;

    public static void main(String args[]){
        savingsAccountOverride hari = new savingsAccountOverride();
        Scanner sc=new Scanner(System.in);
        int amount =sc.nextInt();
        hari.deposit(amount);
        int withdraw=sc.nextInt();
        hari.withdraw(withdraw);
    }

    public void deposit(int amount){
        balance=balance+amount;
        System.out.println("Your current savings is "+balance);
    }

    public void withdraw(int withdrawMoney){
        if(balance-withdrawMoney<=100){
            System.out.println("Your account has no sufficient balance");
        }
        else{
            balance=balance-withdrawMoney;
            System.out.println("Your current balance is "+balance);
        }
    }
    
}