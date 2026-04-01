package Assignment.Lab6.Program9;

import java.sql.*;

public class UsersJDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/AppDB";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, user, password);

            // Insert 5 users
            String insertQuery = "INSERT INTO Users(username, email, role) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(insertQuery);

            pst.setString(1, "alex");
            pst.setString(2, "alex@example.com");
            pst.setString(3, "Admin");
            pst.executeUpdate();

            pst.setString(1, "dipesh");
            pst.setString(2, "dipesh@example.com");
            pst.setString(3, "User");
            pst.executeUpdate();

            pst.setString(1, "supreme");
            pst.setString(2, "supreme@example.com");
            pst.setString(3, "Admin");
            pst.executeUpdate();

            pst.setString(1, "aniruddha");
            pst.setString(2, "aniruddha@example.com");
            pst.setString(3, "User");
            pst.executeUpdate();

            pst.setString(1, "bisuda");
            pst.setString(2, "bisuda@example.com");
            pst.setString(3, "Admin");
            pst.executeUpdate();

            System.out.println("5 Users Inserted Successfully!");

            // Select users with role = 'Admin'
            String selectQuery = "SELECT * FROM Users WHERE role='Admin'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\nUsers with role 'Admin':");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("username") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("role")
                );
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}