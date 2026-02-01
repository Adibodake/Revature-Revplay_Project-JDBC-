package test; // Use the package name you created

import util.DBConnection;
import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if(conn != null) {
                System.out.println("Database connected!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
