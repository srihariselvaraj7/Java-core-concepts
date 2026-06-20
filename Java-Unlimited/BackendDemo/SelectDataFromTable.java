package BackendDemo;

import java.sql.*;
import java.util.*;

public class SelectDataFromTable {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","root","hari");

//            String query="select * from employee";
//            Statement ps=con.createStatement();
//            ResultSet rs=ps.executeQuery(query);

            String query="select * from employee";
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
              System.out.println("Employee Id: "+rs.getString(1));
              System.out.println("Employee Name: "+rs.getString(2));
              System.out.println("Employee Address: "+rs.getString(3));
              System.out.println("Employee Ph_no: "+rs.getInt(4));
              System.out.println("Employee Email: "+rs.getString(1));
                System.out.println("********************");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
