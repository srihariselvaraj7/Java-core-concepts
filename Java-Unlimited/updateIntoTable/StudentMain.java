package updateIntoTable;

import java.util.*;
public class StudentMain {
    public static void main(String args[]) {

        String choice = "";


            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter Reg_no: ");
                String regno = sc.nextLine();
                System.out.println("Enter Name: ");
                String name = sc.nextLine();
                System.out.println("Enter Dept : ");
                String dept = sc.nextLine();
                System.out.println("Enter Ph_number: ");
                long ph_number = sc.nextLong();

                Student s = new Student();
                s.setReg_no(regno);
                s.setName(name);
                s.setDept(dept);
                s.setContact(ph_number);

                StudentDAO obj = new StudentDAO();
                obj.updateStudent(s);
                obj.close();

                System.out.println("Enter Your choice(yes/no) :");
                choice = sc.nextLine();
            } catch (Exception e) {
                e.printStackTrace();
            }
    }

}
