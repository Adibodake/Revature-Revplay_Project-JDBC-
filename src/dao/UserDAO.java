//package dao;
//
//import model.User;
//import util.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class UserDAO {
//
//    // Register a new user
//    public boolean registerUser(User user) {
//        String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, user.getName());
//            ps.setString(2, user.getEmail());
//            ps.setString(3, user.getPassword());
//            ps.setString(4, user.getRole());
//
//            int rows = ps.executeUpdate();
//            return rows > 0; // return true if insert successful
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Login user
//    public User login(String email, String password) {
//        String sql = "SELECT * FROM users WHERE email=? AND password=?";
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, email);
//            ps.setString(2, password);
//
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return new User(
//                        rs.getInt("user_id"),
//                        rs.getString("name"),
//                        rs.getString("email"),
//                        rs.getString("password"),
//                        rs.getString("role")
//                );
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null; // login failed
//    }
//}

//package dao;
//
//import model.User;
//import util.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//
//public class UserDAO {
//
//    // ================= REGISTER USER =================
//    // Returns generated user_id, -1 if failed
//    public int registerUser(User user) {
//
//        String sql = "INSERT INTO users(name, email, password, role) VALUES (?, ?, ?, ?)";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//
//            ps.setString(1, user.getName());
//            ps.setString(2, user.getEmail());
//            ps.setString(3, user.getPassword());
//            ps.setString(4, user.getRole());
//
//            int rows = ps.executeUpdate();
//            if (rows == 0) return -1;
//
//            // Get generated user_id
//            ResultSet rs = ps.getGeneratedKeys();
//            if (rs.next()) {
//                return rs.getInt(1);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return -1;
//    }
//
//    // ================= LOGIN USER =================
//    public User login(String email, String password) {
//
//        String sql = "SELECT * FROM users WHERE email=? AND password=?";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setString(1, email);
//            ps.setString(2, password);
//
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return new User(
//                        rs.getInt("user_id"),
//                        rs.getString("name"),
//                        rs.getString("email"),
//                        rs.getString("password"),
//                        rs.getString("role")
//                );
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//}

//
//package dao;
//
//import model.User;
//import util.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//
//public class UserDAO {
//
//    // ================= REGISTER USER =================
//    // Returns generated user_id, -1 if failed
//    public int registerUser(User user) {
//
//        String sql = "INSERT INTO users(name, email, password, role) VALUES (?, ?, ?, ?)";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//
//            ps.setString(1, user.getName());
//            ps.setString(2, user.getEmail());
//            ps.setString(3, user.getPassword());
//            ps.setString(4, user.getRole());
//
//            int rows = ps.executeUpdate();
//            if (rows == 0) return -1;
//
//            ResultSet rs = ps.getGeneratedKeys();
//            if (rs.next()) {
//                return rs.getInt(1); // generated user_id
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return -1;
//    }
//
//    // ================= LOGIN USER =================
//    public User login(String email, String password) {
//
//        String sql = "SELECT * FROM users WHERE email=? AND password=?";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setString(1, email);
//            ps.setString(2, password);
//
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return new User(
//                        rs.getInt("user_id"),
//                        rs.getString("name"),
//                        rs.getString("email"),
//                        rs.getString("password"),
//                        rs.getString("role")
//                );
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    // ================= CHECK EMAIL EXISTS =================
//    public boolean emailExists(String email) {
//
//        String sql = "SELECT user_id FROM users WHERE email=?";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setString(1, email);
//            ResultSet rs = ps.executeQuery();
//            return rs.next();
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//}


package dao;

import model.User;
import util.DBConnection;

import java.sql.*;

public class UserDAO {

    // ================= REGISTER USER =================
    // Returns generated user_id, -1 if failed
    public int registerUser(User user) {

        String sql = "INSERT INTO users(name, email, password, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail().trim());
            ps.setString(3, user.getPassword().trim());
            ps.setString(4, user.getRole());

            int rows = ps.executeUpdate();
            if (rows == 0) return -1;

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // ================= LOGIN USER (FIXED) =================
    public User login(String email, String password) {

        String sql = "SELECT * FROM users WHERE email=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return null; // email not found
            }

            String dbPassword = rs.getString("password");

            if (!dbPassword.equals(password.trim())) {
                return null; // password mismatch
            }

            return new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("role")
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= CHECK EMAIL EXISTS =================
    public boolean emailExists(String email) {

        String sql = "SELECT user_id FROM users WHERE email=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= UPDATE ROLE TO ARTIST =================
    public boolean upgradeToArtist(int userId) {

        String sql = "UPDATE users SET role='ARTIST' WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
