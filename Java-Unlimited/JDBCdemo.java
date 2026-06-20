import java.sql.*;
public class JDBCdemo {
    public static void main(String args[]) throws Exception{
        String url="jdbc:mysql://localhost:3306/cse_dept";
        String name="root";
        String password="H@ri2004";
        String query="select * from first_yr";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url,name,password);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        while(rs.next()){
            System.out.println(rs.getInt(1));
            System.out.println(rs.getString(2));
            System.out.println(rs.getString(3));
            System.out.println(rs.getLong(4));
            System.out.println(rs.getDate(5)); 
            System.out.println("----------------");
        }
        con.close();
    }
}
