package BackendDemo;

import java.util.*;
import java.sql.*;
public class StoreMultipleDataIntoTable {
    public static void main(String args[]){
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","root","hari");
            String query="insert into employee values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);

            Scanner sc = new Scanner(System.in);
            String choice="";

            do {
                System.out.println("Enter Id: ");
                String Id = sc.nextLine();
                System.out.println("Enter name: ");
                String name = sc.nextLine();
                System.out.println("Enter Address: ");
                String address = sc.nextLine();
                System.out.println("Enter Ph_number: ");
                int ph_number = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Email: ");
                String email = sc.nextLine();

                ps.setString(1,Id);
                ps.setString(2,name);
                ps.setString(3,address);
                ps.setInt(4,ph_number);
                ps.setString(5,email);

                ps.addBatch();

                System.out.println("Enter Your Choice(Yes/No): ");
                choice=sc.nextLine();

            }while(choice.equals("Yes"));

            ps.executeBatch();
            System.out.println();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
