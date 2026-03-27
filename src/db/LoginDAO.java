package db;

import java.sql.*;

public class LoginDAO {

    // ✅ Check user
    public static boolean validateUser(String username, String password) {

        boolean status = false;

        try {
            Connection con = DBConnection1.getConnection();

            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ✅ Store new user
    public static void storeUser(String username, String password) {

        try {
            Connection con = DBConnection1.getConnection();

            String query = "INSERT INTO users(username, password) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ps.executeUpdate();

            System.out.println("✅ User stored");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Store login history
    public static void storeLogin(String username) {

        try {
            Connection con = DBConnection1.getConnection();

            String query = "INSERT INTO login_history(username) VALUES (?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}