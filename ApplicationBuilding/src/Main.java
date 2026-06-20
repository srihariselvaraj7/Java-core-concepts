import java.util.*;
public class Main {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter CusId: ");
        int cusId = sc.nextInt();

        System.out.print("Enter AccNum: ");
        long accNum = sc.nextLong();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Bank bank=new Bank(cusId,accNum,name,balance,password);

        System.out.println("Enter password to login ");
        String loginPwd=sc.nextLine();
        if(bank.authenticate(loginPwd))
            System.out.println("Login Successfully!!");
        else
            System.out.println("Invalid Password");
    }
}