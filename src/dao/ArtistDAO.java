//package dao;
//
//import util.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//
//public class ArtistDAO {
//
//    public boolean addArtist(int userId, String bio, String genre, String socialLinks) {
//
//        String sql = "INSERT INTO artists(user_id, bio, genre, social_links) VALUES (?,?,?,?)";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setString(2, bio);
//            ps.setString(3, genre);
//            ps.setString(4, socialLinks);
//
//            return ps.executeUpdate() > 0;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
//
//package dao;
//
//import model.Artist;
//import util.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class ArtistDAO {
//
//    // Add a new artist and return the generated artist_id, -1 if failed
//    public int addArtist(int userId, String bio, String genre, String socialLinks) {
//        String sql = "INSERT INTO artists(user_id, bio, genre, social_links) VALUES (?,?,?,?)";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
//
//            ps.setInt(1, userId);
//            ps.setString(2, bio);
//            ps.setString(3, genre);
//            ps.setString(4, socialLinks);
//
//            int rows = ps.executeUpdate();
//            if (rows == 0) return -1;
//
//            // Get generated artist_id
//            ResultSet rs = ps.getGeneratedKeys();
//            if (rs.next()) return rs.getInt(1);
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return -1; // failed
//    }
//
//    // Get artist details by artistId
//    public Artist getArtistById(int artistId) {
//        String sql = "SELECT * FROM artists WHERE artist_id=?";
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, artistId);
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                Artist artist = new Artist();
//                artist.setArtistId(rs.getInt("artist_id"));
//                artist.setUserId(rs.getInt("user_id"));
//                artist.setBio(rs.getString("bio"));
//                artist.setGenre(rs.getString("genre"));
//                artist.setSocialLinks(rs.getString("social_links"));
//                return artist;
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null; // not found
//    }
//}
//
//package dao;
//
//import util.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//
//public class ArtistDAO {
//
//    // Add new artist
//    public boolean addArtist(int userId, String bio, String genre, String socialLinks) {
//
//        String sql = "INSERT INTO artists(user_id, bio, genre, social_links) VALUES (?,?,?,?)";
//
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setString(2, bio);
//            ps.setString(3, genre);
//            ps.setString(4, socialLinks);
//
//            // Return true if at least 1 row inserted
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
//package dao;
//
//import util.DBConnection;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//
//public class ArtistDAO {
//
//    // Add artist profile safely
//    public boolean addArtist(int userId, String bio, String genre, String socialLinks) {
//
//        // First check if artist already exists
//        String checkSql = "SELECT COUNT(*) FROM artists WHERE user_id=?";
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
//
//            checkPs.setInt(1, userId);
//            ResultSet rs = checkPs.executeQuery();
//            if (rs.next() && rs.getInt(1) > 0) {
//                System.out.println("❌ Artist profile already exists for this user!");
//                return false;
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//
//        // Insert new artist
//        String sql = "INSERT INTO artists(user_id, bio, genre, social_links) VALUES (?,?,?,?)";
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setString(2, bio);
//            ps.setString(3, genre);
//            ps.setString(4, socialLinks);
//
//            return ps.executeUpdate() > 0;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}


package dao;

import model.Artist;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtistDAO {

    // ✅ Create artist profile
    public int addArtist(int userId, String bio, String genre, String socialLinks) {
        String sql = "INSERT INTO artists (user_id, bio, genre, social_links) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, bio);
            ps.setString(3, genre);
            ps.setString(4, socialLinks);

            return ps.executeUpdate();

        } catch (SQLException e) {
            return 0;
        }
    }

    // ✅ Search artists
    public List<Artist> searchArtists(String keyword) {
        List<Artist> list = new ArrayList<>();
        String sql = "SELECT * FROM artists WHERE genre LIKE ? OR bio LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Artist a = new Artist();
                a.setArtistId(rs.getInt("artist_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setGenre(rs.getString("genre"));
                a.setBio(rs.getString("bio"));
                a.setSocialLinks(rs.getString("social_links"));
                list.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ Get artist by name
    public Artist getArtistByName(String name) {
        String sql = """
            SELECT a.* FROM artists a
            JOIN users u ON a.user_id = u.user_id
            WHERE u.name LIKE ?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Artist a = new Artist();
                a.setArtistId(rs.getInt("artist_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setGenre(rs.getString("genre"));
                a.setBio(rs.getString("bio"));
                a.setSocialLinks(rs.getString("social_links"));
                return a;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
