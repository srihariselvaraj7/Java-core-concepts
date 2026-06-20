package BackendDemo;

import java.io.FileInputStream;
import java.util.*;
import java.sql.*;
import java.io.*;

public class FileReadinDb {
    public static void main(String args[]) {
        try {
            File f = new File("C:\\Users\\Srihari Selvaraj\\Pictures\\Camera Roll\\panda.jpg");
            FileInputStream fin = new FileInputStream(f);
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","root","hari");
            PreparedStatement ps=con.prepareStatement("insert into image values(?,?)");
            ps.setString(1,"img-2");
            ps.setBinaryStream(2,fin,fin.available());

            int rs = ps.executeUpdate();
            if(rs>0){
                System.out.print(rs+" row affected...");
            }

        } catch (Exception e) {
           e.printStackTrace();
        }
    }
}
