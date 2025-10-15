package trainManager;
import pack_main.*;
import pack_connection.*;
import java.util.*;
import java.sql.*;
public class Train_Manager {
	public static void viewTrains(Connection con) {
	    try {
	        Statement stmt = con.createStatement();
	        String query = "SELECT train_no, train_name, from_station, to_station, total_seats, seats_left FROM trains ORDER BY train_no";
	        ResultSet rs = stmt.executeQuery(query);

	        boolean found = false;
	        System.out.println("===== Available Trains =====");
	        while (rs.next()) {
	            found = true;
	            System.out.println("----------------------------------");
	            System.out.println("Train No     : " + rs.getInt("train_no"));
	            System.out.println("Train Name   : " + rs.getString("train_name"));
	            System.out.println("From Station : " + rs.getString("from_station"));
	            System.out.println("To Station   : " + rs.getString("to_station"));
	            System.out.println("Total Seats  : " + rs.getInt("total_seats"));
	            System.out.println("Seats Left   : " + rs.getInt("seats_left"));
	        }

	        if (!found) {
	            System.out.println("No trains available.");
	        }

	        rs.close();
	        stmt.close();

	    } catch (Exception e) {
	        System.out.println("Error while fetching trains: " + e.getMessage());
	    }
	}
	public static void addTrain(Connection con, int train_no, String train_name, String from_station, String to_station, int total_seats) {
	    try {
	        Statement stmt = con.createStatement();

	        
	        ResultSet rs = stmt.executeQuery("SELECT train_no FROM trains WHERE train_no = " + train_no);
	        if (rs.next())
	        {
	            System.out.println(" Train No " + train_no + " already exists! Cannot add duplicate.");
	        }
	        else 
	        {
	            int seats_left = total_seats;
	            String query = "INSERT INTO trains (train_no, train_name, from_station, to_station, total_seats, seats_left) " +
	                           "VALUES (" + train_no + ", '" + train_name + "', '" + from_station + "', '" + to_station + "', " +
	                           total_seats + ", " + seats_left + ")";
	            int rows = stmt.executeUpdate(query);
	            con.commit();
	            if (rows > 0) {
	                System.out.println(" Train added successfully!");
	            } else {
	                System.out.println(" Failed to add train.");
	            }
	        }

	        rs.close();
	        stmt.close();

	    } catch (Exception e) {
	        System.out.println("Error while adding train: " + e.getMessage());
	    }
	}


	
	public static void deleteTrain(Connection con, int train_no) {
	    try {
	        Statement stmt = con.createStatement();

	        String query = "DELETE FROM trains WHERE train_no = " + train_no;

	        int rows = stmt.executeUpdate(query);

	        if (rows > 0)
	        {
	            System.out.println(" Train with Train No " + train_no + " deleted successfully!");
	        } else 
	        {
	            System.out.println(" No train found with Train No " + train_no);
	        }

	        stmt.close();
	    } catch (Exception e)
	    {
	        System.out.println("Error while deleting train: " + e.getMessage());
	    }
	}

		
		
	
	
	
	}



