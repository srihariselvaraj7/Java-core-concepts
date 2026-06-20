package BackendDemo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;

public class StoreDataIntoTable {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
         try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","root","hari");
            System.out.println("Enter Id: ");
            String Id=sc.nextLine();
            System.out.println("Enter name: ");
            String name=sc.nextLine();
            System.out.println("Enter Address: ");
            String address=sc.nextLine();
            System.out.println("Enter Ph_number: ");
            int ph_number=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Email: ");
            String email=sc.nextLine();

            String query="insert into employee values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,Id);
            ps.setString(2,name);
            ps.setString(3,address);
            ps.setInt(4,ph_number);
            ps.setString(5,email);
            int res=ps.executeUpdate();
            if(res>0)
            {
                System.out.println("Successfully Inserted");
            }
        }
         catch (Exception e) {
             e.printStackTrace();
         }
    }
 }
