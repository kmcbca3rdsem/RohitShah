package Assignment.Lab6.Program7;

import java.sql.*;

public class UpdateStudentMarks {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/School";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, user, password);

            // Update marks for a specific student ID
            String updateQuery = "UPDATE Student SET marks = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(updateQuery);

            // Example: Update student with ID 3
            pst.setInt(1, 85); // new marks
            pst.setInt(2, 3);  // student ID
            int rows = pst.executeUpdate();
            System.out.println(rows + " student(s) updated.");

            // Display all students
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Student");
            System.out.println("\nStudent Records:");
            while (rs.next()) {
                System.out.printf("%d | %s | %d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("marks"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}