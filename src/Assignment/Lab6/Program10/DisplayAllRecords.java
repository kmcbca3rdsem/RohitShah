package Assignment.Lab6.Program10;

import java.sql.*;

public class DisplayAllRecords {
    public static void main(String[] args) {
        // Database URL, username, password
        String url = "jdbc:mysql://localhost:3306/AppDB";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // 1. Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to database
            Connection con = DriverManager.getConnection(url, user, password);

            // 3. Query all records from Users table
            String query = "SELECT * FROM Users";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("All records from Users table:");
            System.out.println("ID | Username | Email | Role");

            // 4. Loop through result set
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("username") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("role")
                );
            }

            // 5. Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}