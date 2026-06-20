package insertIntoTable;

import java.util.Scanner;

public class EmployeeMain {
    public static void main(String args[]){
        String choice="";

        do {
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter Id: ");
                String Id = sc.nextLine();
                System.out.println("Enter name: ");
                String name = sc.nextLine();
                System.out.println("Enter Ph_number: ");
                int ph_number = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Email: ");
                String email = sc.nextLine();

                Employee e = new Employee();
                e.setE_id(Id);
                e.setE_name(name);
                e.setContact(ph_number);
                e.setEmail(email);

                EmployeeDAO obj = new EmployeeDAO();
                obj.insertEmployee(e);
                obj.close();

                System.out.println("Enter Your Choice(yes/no): ");
                choice = sc.nextLine();
            }
        catch(Exception ex){
            ex.printStackTrace();
            }
        } while (choice.equals("yes")) ;
    }
}
