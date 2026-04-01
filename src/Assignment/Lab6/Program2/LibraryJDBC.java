package Assignment.Lab6.Program2;

import java.sql.*;

public class LibraryJDBC {
    public static void main(String[] args) {
        // Database URL, username, password
        String url = "jdbc:mysql://localhost:3306/Library";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 3. Query books of category "Science"
            String query = "SELECT * FROM Books WHERE category = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "Science");

            ResultSet rs = pst.executeQuery();

            System.out.println("Books in Science Category:");
            System.out.println("------------------------------------");

            // 4. Display results
            while (rs.next()) {
                System.out.println(
                        rs.getInt("book_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getString("category")
                );
            }

            // 5. Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}