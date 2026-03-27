package db;

import java.sql.Connection;

public class TestConnection1 {

    public static void main(String[] args) {

        Connection con = DBConnection1.getConnection();

        if (con != null) {
            System.out.println("✅ Connection Test Successful!");
        } else {
            System.out.println("❌ Connection Test Failed!");
        }
    }
}