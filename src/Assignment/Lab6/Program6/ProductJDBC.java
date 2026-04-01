package Assignment.Lab6.Program6;

import java.sql.*;

public class ProductJDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Store";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, user, password);

            // Insert 5 products
            String insertQuery = "INSERT INTO Product(name, price, quantity) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(insertQuery);

            pst.setString(1, "Laptop");
            pst.setDouble(2, 1200);
            pst.setInt(3, 10);
            pst.executeUpdate();

            pst.setString(1, "Mouse");
            pst.setDouble(2, 50);
            pst.setInt(3, 50);
            pst.executeUpdate();

            pst.setString(1, "Keyboard");
            pst.setDouble(2, 80);
            pst.setInt(3, 30);
            pst.executeUpdate();

            pst.setString(1, "Monitor");
            pst.setDouble(2, 300);
            pst.setInt(3, 15);
            pst.executeUpdate();

            pst.setString(1, "USB Cable");
            pst.setDouble(2, 20);
            pst.setInt(3, 100);
            pst.executeUpdate();

            System.out.println("5 products inserted successfully!");

            // Delete products with price < 100
            String deleteQuery = "DELETE FROM Product WHERE price < 100";
            Statement st = con.createStatement();
            int deleted = st.executeUpdate(deleteQuery);
            System.out.println(deleted + " products deleted with price below 100.");

            // Display remaining products
            ResultSet rs = st.executeQuery("SELECT * FROM Product");
            System.out.println("\nRemaining Products:");
            while (rs.next()) {
                System.out.printf("%d | %s | %.2f | %d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"));
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}