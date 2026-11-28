
import java.sql.*;
import java.util.Scanner;

public class CustomerManagement {

    static final String URL = "jdbc:mysql://localhost:3306/shopping";
    static final String USER = "root";
    static final String PASSWORD = "MySQL@123";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n===== CUSTOMER INFORMATION MANAGEMENT =====");
                System.out.println("1. Register New Customer");
                System.out.println("2. Display All Customers");
                System.out.println("3. Search Customer By ID");
                System.out.println("4. Search Customer By Phone");
                System.out.println("5. Display Customers By City");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Customer ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter City: ");
                        String city = sc.nextLine();

                        String insert = "INSERT INTO customers VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setString(3, email);
                        ps.setString(4, phone);
                        ps.setString(5, city);

                        int result = ps.executeUpdate();

                        if (result > 0) {
                            System.out.println("Customer Registered Successfully!");
                        }

                        ps.close();
                        break;

                    case 2:
                        String allQuery = "SELECT * FROM customers";

                        PreparedStatement ps2 = con.prepareStatement(allQuery);
                        ResultSet rs2 = ps2.executeQuery();

                        boolean foundAll = false;

                        while (rs2.next()) {
                            foundAll = true;
                            System.out.println("\nCustomer ID: " + rs2.getInt("customer_id"));
                            System.out.println("Name: " + rs2.getString("customer_name"));
                            System.out.println("Email: " + rs2.getString("email"));
                            System.out.println("Phone: " + rs2.getString("phone"));
                            System.out.println("City: " + rs2.getString("city"));
                        }

                        if (!foundAll) {
                            System.out.println("No Customers Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    case 3:
                        System.out.print("Enter Customer ID: ");
                        int searchId = sc.nextInt();

                        String idQuery = "SELECT * FROM customers WHERE customer_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(idQuery);
                        ps3.setInt(1, searchId);

                        ResultSet rs3 = ps3.executeQuery();

                        if (rs3.next()) {
                            System.out.println("Customer ID: " + rs3.getInt("customer_id"));
                            System.out.println("Name: " + rs3.getString("customer_name"));
                            System.out.println("Email: " + rs3.getString("email"));
                            System.out.println("Phone: " + rs3.getString("phone"));
                            System.out.println("City: " + rs3.getString("city"));
                        } else {
                            System.out.println("Customer Not Found!");
                        }

                        rs3.close();
                        ps3.close();
                        break;

                    case 4:
                        System.out.print("Enter Phone Number: ");
                        String searchPhone = sc.nextLine();

                        String phoneQuery = "SELECT * FROM customers WHERE phone = ?";

                        PreparedStatement ps4 = con.prepareStatement(phoneQuery);
                        ps4.setString(1, searchPhone);

                        ResultSet rs4 = ps4.executeQuery();

                        if (rs4.next()) {
                            System.out.println("Customer ID: " + rs4.getInt("customer_id"));
                            System.out.println("Name: " + rs4.getString("customer_name"));
                            System.out.println("Email: " + rs4.getString("email"));
                            System.out.println("Phone: " + rs4.getString("phone"));
                            System.out.println("City: " + rs4.getString("city"));
                        } else {
                            System.out.println("Customer Not Found!");
                        }

                        rs4.close();
                        ps4.close();
                        break;

                    case 5:
                        System.out.print("Enter City: ");
                        String searchCity = sc.nextLine();

                        String cityQuery = "SELECT * FROM customers WHERE city = ?";

                        PreparedStatement ps5 = con.prepareStatement(cityQuery);
                        ps5.setString(1, searchCity);

                        ResultSet rs5 = ps5.executeQuery();

                        boolean foundCity = false;

                        while (rs5.next()) {
                            foundCity = true;
                            System.out.println("\nCustomer ID: " + rs5.getInt("customer_id"));
                            System.out.println("Name: " + rs5.getString("customer_name"));
                            System.out.println("Email: " + rs5.getString("email"));
                            System.out.println("Phone: " + rs5.getString("phone"));
                            System.out.println("City: " + rs5.getString("city"));
                        }

                        if (!foundCity) {
                            System.out.println("No Customers Found in This City!");
                        }

                        rs5.close();
                        ps5.close();
                        break;

                    case 6:
                        System.out.println("Thank You!");
                        con.close();
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
