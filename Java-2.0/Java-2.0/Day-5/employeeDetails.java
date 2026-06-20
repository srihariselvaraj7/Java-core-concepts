import java.util.*;
class person{

    void getFirstname(String firstName){
        System.out.println("Your first name is: "+firstName);
    }

    void getLastname(String lastName){
        System.out.println("Your last name is: "+lastName);
    }
}


class employeeDetails extends person {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your First Name:");
        String F_name=sc.nextLine();
        System.out.println("Enter Your Last Name:");
        String L_name=sc.nextLine();
        System.out.println("Enter Your Id:");
        int id=sc.nextInt();
        employeeDetails details=new employeeDetails();
        details.getFirstname(F_name);
        details.getLastname(L_name);
        details.getEmpId(id); 
    }
    void getEmpId(int id){
        System.out.println("Your Id is: "+id);
    }
    void getLastname(String lastName){
        System.out.println("Your last name is: "+lastName);
        System.out.println("Your job role is Fullstack Developer");
    }
}

