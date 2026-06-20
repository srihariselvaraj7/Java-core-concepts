package updateIntoTable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDAO implements StudentInterface{

    String driver="com.mysql.cj.jdbc.Driver";
    String url="jdbc:mysql://localhost:3306/hari";
    String user="root";
    String password="hari2004";
    Connection con;

    public StudentDAO() throws Exception{
        Class.forName(driver);
        con= DriverManager.getConnection(url,user,password);
    }

    public void close() throws Exception{
        con.close();
    }


    public void insertStudent(Student s) throws Exception {

    }


    public void updateStudent(Student s) throws Exception {
        PreparedStatement ps=con.prepareStatement("update student set contact=? where s_name=?");

        ps.setLong(1,s.getContact());
        ps.setString(2,s.getName());

        ps.executeUpdate();

    }


    public void deleteStudent(Student s) throws Exception {

    }


    public void retriveStudent(Student s) throws Exception {

    }
}
