package ticket_Manager;
import pack_main.*;
import pack_connection.*;
import java.util.*;
import java.sql.*;
import userManager.*;
public class Ticket_Manager {
	
	public static void bookTicket(Connection con, int userId, int trainNo, int seatsToBook) 
	{
	    try {
	        Statement stmt = con.createStatement();

	    
	        String checkSeatsQuery = "SELECT train_name, seats_left FROM trains WHERE train_no = " + trainNo;
	        ResultSet rs = stmt.executeQuery(checkSeatsQuery);

	        if (!rs.next()) 
	        {
	            System.out.println(" Train not found!");
	            rs.close();
	            stmt.close();
	            return;
	        }

	        String trainName = rs.getString("train_name");
	        int seatsLeft = rs.getInt("seats_left");

	        if (seatsLeft < seatsToBook) {
	            System.out.println(" Only " + seatsLeft + " seats available on " + trainName);
	            rs.close();
	            stmt.close();
	            return;
	        }
	        

	        int newTicketId = 1;
	        ResultSet rsMax = stmt.executeQuery("SELECT NVL(MAX(ticket_id),0) AS max_id FROM tickets");
	        if (rsMax.next()) {
	            newTicketId = rsMax.getInt("max_id") + 1;
	        }
	        rsMax.close();

	    
	        String insertQuery = "INSERT INTO tickets (ticket_id, user_id, train_no, seats_booked) " +
	                             "VALUES (" + newTicketId + ", " + userId + ", " + trainNo + ", " + seatsToBook + ")";
	        stmt.executeUpdate(insertQuery);

	    
	        String updateSeats = "UPDATE trains SET seats_left = seats_left - " + seatsToBook + 
	                             " WHERE train_no = " + trainNo;
	        stmt.executeUpdate(updateSeats);

	        System.out.println(" Ticket booked successfully for " + seatsToBook + " seats on " + trainName);

	        rs.close();
	        stmt.close();

	    } catch (SQLException e) {
	        System.out.println("Error booking ticket: " + e.getMessage());
	    }
	}


	public static void cancelTicket(Connection con, int userId, int ticket_id) {
	    try {
	        Statement stmt = con.createStatement();
	        String selectQuery = "SELECT t.ticket_id, t.user_id, tr.train_no, tr.train_name, t.seats_booked "
	                + "FROM tickets t "
	                + "INNER JOIN trains tr ON t.train_no = tr.train_no "
	                + "WHERE t.ticket_id = " + ticket_id + " AND t.user_id = " + userId;

	        ResultSet rs = stmt.executeQuery(selectQuery);
	        if (rs.next()) {
	            int trainNo = rs.getInt("train_no");
	            int seatsBooked = rs.getInt("seats_booked");

	            System.out.println("Cancelling Ticket...");
	            System.out.println("Ticket ID: " + rs.getInt("ticket_id"));
	            System.out.println("Train No: " + trainNo);
	            System.out.println("Train Name: " + rs.getString("train_name"));
	            System.out.println("Seats Booked: " + seatsBooked);

	            String deleteQuery = "DELETE FROM tickets WHERE ticket_id = " + ticket_id;
	            int rows = stmt.executeUpdate(deleteQuery);

	            if (rows > 0) {
	              
	                stmt.executeUpdate("UPDATE trains SET seats_left = seats_left + " + seatsBooked +
	                                   " WHERE train_no = " + trainNo);
	                System.out.println(" Ticket successfully cancelled and seats restored!");
	            } else {
	                System.out.println(" Failed to cancel the ticket.");
	            }
	        } else {
	            System.out.println(" No ticket found with this ID for your account.");
	        }

	        rs.close();
	        stmt.close();

	    } catch (Exception e) {
	        System.out.println(" Error: " + e.getMessage());
	    }
	}


	




    public static void viewAllTickets(Connection con) {
        try {
            Statement stmt = con.createStatement();
            String query = "SELECT t.ticket_id, t.user_id, u.username, u.role, t.train_no, tr.train_name, t.seats_booked "
                         + "FROM tickets t "
                         + "INNER JOIN users u ON t.user_id = u.user_id "
                         + "INNER JOIN trains tr ON t.train_no = tr.train_no "
                         + "ORDER BY t.ticket_id";

            ResultSet rs = stmt.executeQuery(query);
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("===================================");
                System.out.println("Ticket ID    : " + rs.getInt("ticket_id"));
                System.out.println("User ID      : " + rs.getInt("user_id"));
                System.out.println("Username     : " + rs.getString("username"));
                System.out.println("Role         : " + rs.getString("role"));
                System.out.println("Train No     : " + rs.getInt("train_no"));
                System.out.println("Train Name   : " + rs.getString("train_name"));
                System.out.println("Seats Booked : " + rs.getInt("seats_booked"));
            }

            if (!found) {
                System.out.println("No tickets found in the system.");
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Error while fetching tickets: " + e.getMessage());
        }
    }

}
