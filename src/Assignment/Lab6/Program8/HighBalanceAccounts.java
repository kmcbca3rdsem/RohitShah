package Assignment.Lab6.Program8;

import java.sql.*;

public class HighBalanceAccounts {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Bank";
        String user = "root";
        String password = "Ro#itShah12";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver
            Connection con = DriverManager.getConnection(url, user, password);

            String query = "SELECT * FROM Account WHERE balance > 100000";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("Accounts with balance > 1,00,000:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getDouble("balance"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}