package Assignment.Lab6.Program5;

import java.sql.*;

public class HospitalJDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Hospital";
        String user = "root";
        String password = "Ro#itShah12";
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, user, password);

            // Query patients in ICU
            String query = "SELECT * FROM Patient WHERE ward = 'ICU'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("Patients admitted in ICU:");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("ward"));
            }

            // Close connection
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}