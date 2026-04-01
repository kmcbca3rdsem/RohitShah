package Assignment.Lab6.Program4;

import java.sql.*;

public class InventoryJDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Inventory";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            // Product data: {name, quantity, price}
            Object[][] products = {
                    {"Laptop", 3, 75000.0},
                    {"Mouse", 10, 500.0},
                    {"Keyboard", 2, 1500.0},
                    {"Monitor", 1, 12000.0},
                    {"USB Cable", 8, 250.0}
            };

            // Insert products using loop
            String insertQuery = "INSERT INTO Product(name, quantity, price) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(insertQuery);
            for (Object[] p : products) {
                pst.setString(1, (String)p[0]);
                pst.setInt(2, (int)p[1]);
                pst.setDouble(3, (double)p[2]);
                pst.executeUpdate();
            }

            System.out.println("Products inserted successfully!");

            // Retrieve items with quantity < 5
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM Product WHERE quantity < 5");
            System.out.println("\nProducts with quantity < 5:");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %.2f%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}