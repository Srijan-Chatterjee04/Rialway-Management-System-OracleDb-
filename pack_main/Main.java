package pack_main;
import java.util.Scanner;
import java.sql.Connection;
import pack_connection.GetConnection;
import ticket_Manager.*;
import trainManager.*;
import userManager.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String user = "railway";
            String pass = "rail";

            Connection con = GetConnection.connect(user, pass);
            if (con == null) {
                System.out.println(" Connection failed!");
                return;
            }
            System.out.println(" Database connected successfully.");

            boolean exit = false;

            while (!exit) {
                System.out.println("\n===== Railway Reservation System =====");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Admin Login");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                case 1: 
                    System.out.print("Enter new username: ");
                    String regUser = sc.nextLine();
                    System.out.print("Enter new password: ");
                    String regPass = sc.nextLine();
                    User_Manager.register(con, regUser, regPass, "user");
                    break;

                    case 2:
                        System.out.print("Enter username: ");
                        String uName = sc.nextLine();
                        System.out.print("Enter password: ");
                        String uPass = sc.nextLine();
                        if (User_Manager.login(con, uName, uPass, "user")) 
                        {
                            userMenu(con, sc);
                        }
                        break;

                    case 3:
                        System.out.print("Enter username: ");
                        String aName = sc.nextLine();
                        System.out.print("Enter password: ");
                        String aPass = sc.nextLine();
                        if (User_Manager.login(con, aName, aPass, "admin")) {
                            adminMenu(con, sc);
                        }
                        break;

                    case 4:
                        exit = true;
                        System.out.println(" Exiting system. Goodbye!");
                        break;

                    default:
                        System.out.println(" Invalid choice. Try again.");
                }
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    
    private static void userMenu(Connection con, Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\nWelcome, " + User_Manager.getLoggedInUsername() + "!");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    Train_Manager.viewTrains(con);
                    break;

                case 2:
                    System.out.print("Enter Train No: ");
                    int trainNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter seats to book: ");
                    int seats = sc.nextInt();
                    sc.nextLine();
                    Ticket_Manager.bookTicket(con, User_Manager.getLoggedInUserId(), trainNo, seats);
                    break;
                case 3:
                    System.out.print("Enter the Ticket ID to cancel: ");
                    int ticket_id = sc.nextInt();
                    sc.nextLine();
                    Ticket_Manager.cancelTicket(con, User_Manager.getLoggedInUserId(), ticket_id);

                     break;
                case 4:
                    User_Manager.logout();
                    back = true;
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }

    
    private static void adminMenu(Connection con, Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Admin Menu ===");
            System.out.println("1. Add Train");
            System.out.println("2. Delete Train");
            System.out.println("3. View All Tickets");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Train No: ");
                    int tno = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Train Name: ");
                    String tname = sc.nextLine();
                    System.out.print("Enter From Station: ");
                    String from = sc.nextLine();
                    System.out.print("Enter To Station: ");
                    String to = sc.nextLine();
                    System.out.print("Enter Total Seats: ");
                    int total = sc.nextInt();
                    sc.nextLine();
                    Train_Manager.addTrain(con, tno, tname, from, to, total);
                    break;

                case 2:
                    System.out.print("Enter Train No to delete: ");
                    int delNo = sc.nextInt();
                    sc.nextLine();
                    Train_Manager.deleteTrain(con, delNo);
                    break;

                case 3:
                    Ticket_Manager.viewAllTickets(con);
                    break;

                case 4:
                    User_Manager.logout();
                    back = true;
                    break;

                default:
                    System.out.println(" Invalid choice.");
            }
        }
    }
}
