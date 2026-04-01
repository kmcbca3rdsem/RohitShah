package Assignment.Lab6.Program3;

import java.sql.*;

public class EmployeeUpdateHR {
    public static void main(String[] args) {
        // 1. Database connection details
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // 2. Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 4. Update salary for HR department
            String updateQuery = "UPDATE Employee SET salary = salary + 5000 WHERE department = ?";
            PreparedStatement pst = con.prepareStatement(updateQuery);
            pst.setString(1, "HR");

            int rows = pst.executeUpdate(); // execute the update
            System.out.println(rows + " HR employee(s) updated successfully.");

            // 5. Retrieve updated HR records
            String selectQuery = "SELECT * FROM Employee WHERE department = 'HR'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\nUpdated HR Employees:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getDouble("salary")
                );
            }

            // 6. Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}