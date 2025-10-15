package pack_connection;

import java.sql.*;

public class GetConnection {

    private static final String url = "jdbc:oracle:thin:@localhost:1521:xe";

    
    public static Connection connect(String user, String pass) {
        try {
          
            Class.forName("oracle.jdbc.driver.OracleDriver");

            
            Connection con = DriverManager.getConnection(url, user, pass);
            
            return con; 
        }
        catch (Exception e)
        {
            System.out.println(" Connection failed: " + e.getMessage());
            return null; 
        }
    }
}