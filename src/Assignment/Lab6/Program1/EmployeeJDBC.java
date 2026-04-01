package Assignment.Lab6.Program1;

import java.sql.*;

public class EmployeeJDBC {
    public static void main(String[] args) {
        // Database URL, username, password
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);

            String insertQuery = "INSERT INTO Employee(name, salary) VALUES (?, ?)";
            PreparedStatement pst = con.prepareStatement(insertQuery);

// Insert records without ID
            pst.setString(1, "Alex");
            pst.setDouble(2, 60000);
            pst.executeUpdate();

            pst.setString(1, "Bisuda");
            pst.setDouble(2, 45000);
            pst.executeUpdate();

            pst.setString(1, "Dipesh");
            pst.setDouble(2, 70000);
            pst.executeUpdate();

            pst.setString(1, "Matrix");
            pst.setDouble(2, 52000);
            pst.executeUpdate();

            pst.setString(1, "Supreme");
            pst.setDouble(2, 30000);
            pst.executeUpdate();

            System.out.println("5 Records Inserted Successfully!");

            // 4. Retrieve records with salary > 50000
            String selectQuery = "SELECT * FROM Employee WHERE salary > 50000";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\nEmployees with Salary > 50000:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("salary")
                );
            }

            // 5. Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}