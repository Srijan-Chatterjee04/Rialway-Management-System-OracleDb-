package userManager;
import pack_main.*;
import pack_connection.*;
import java.util.*;
import java.sql.*;
public class User_Manager {
    private static int loggedInUserId = -1;
    private static String loggedInUsername = null;
    private static String loggedInRole = null;

    
    public static void register(Connection con, String username, String password, String role)
    {
        try {
            Statement stmt = con.createStatement();

            int newUserId = 1;
            ResultSet rs = stmt.executeQuery("SELECT NVL(MAX(user_id), 0) AS max_id FROM users");
            if (rs.next()) {
                newUserId = rs.getInt("max_id") + 1;
            }

            
            String query = "INSERT INTO users (user_id, username, password, role) VALUES (" +
                            newUserId + ", '" + username + "', '" + password + "', '" + role + "')";
            int rows = stmt.executeUpdate(query);

            if (rows > 0) 
            {
                System.out.println(" User registered successfully with ID: " + newUserId);
            } else {
                System.out.println(" Failed to register user.");
            }

            rs.close();
            stmt.close();
        } catch (Exception e)
        {
            System.out.println(" Registration error: " + e.getMessage());
        }
    }

    

public static boolean login(Connection con, String username, String password, String expectedRole) {
    try {
        String query = "SELECT user_id, username, role FROM users WHERE username = '" + username +
                       "' AND password = '" + password +
                       "' AND role = '" + expectedRole + "'";

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        if (rs.next()) {
            loggedInUserId = rs.getInt("user_id");  
            System.out.println(" Login successful. Welcome, " + username + " (" + expectedRole + ")");
            rs.close();
            stmt.close();
            return true;
        } else {
            System.out.println(" Invalid username or password.");
            rs.close();
            stmt.close();
            return false;
        }

    } catch (SQLException e)
    {
        System.out.println(" Login error: " + e.getMessage());
        return false;
    }
}

    public static void logout() {
        System.out.println(" Logged out: " + loggedInUsername);
        loggedInUserId = -1;
        loggedInUsername = null;
        loggedInRole = null;
    }

    public static int getLoggedInUserId() 
    {
        return loggedInUserId;
    }

    public static String getLoggedInUsername() 
    {
        return loggedInUsername;
    }

    public static boolean isAdmin() 
    {
        return "admin".equalsIgnoreCase(loggedInRole);
    }
}