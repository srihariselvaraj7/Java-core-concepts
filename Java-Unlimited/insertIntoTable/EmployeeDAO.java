package insertIntoTable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class EmployeeDAO implements EmployeeInterface {

    String driver="com.mysql.cj.jdbc.Driver";
    String url="jdbc:mysql://localhost:3306/hari";
    String user="root";
    String password="hari2004";
    Connection con;

    public EmployeeDAO() throws Exception{
        Class.forName(driver);
        con= DriverManager.getConnection(url,user,password);
    }

    public void close() throws Exception{
        con.close();
    }

    public void insertEmployee(Employee e) throws Exception {
        PreparedStatement ps=con.prepareStatement("insert into employee values(?,?,?,?)");

        ps.setString(1,e.getE_id());
        ps.setString(2,e.getE_name());
        ps.setInt(3,e.getContact());
        ps.setString(4, e.getEmail());

        int res= ps.executeUpdate();

        if(res>0){
            System.out.println(res+"rows affected");
        }
    }

    public void deleteEmployee(Employee e) throws Exception {

    }

    public void updateEmployee(Employee e) throws Exception {

    }

    public void retriveEmployee(Employee e) throws Exception {

    }
}
