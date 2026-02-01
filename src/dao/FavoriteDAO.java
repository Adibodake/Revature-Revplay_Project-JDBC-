package dao;

import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDAO {

    // Add song to favorites
    public boolean addFavorite(int userId, int songId) {
        String sql = "INSERT INTO favorites(user_id, song_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, songId);
            int row = ps.executeUpdate();
            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Remove song from favorites
    public boolean removeFavorite(int userId, int songId) {
        String sql = "DELETE FROM favorites WHERE user_id = ? AND song_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, songId);
            int row = ps.executeUpdate();
            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all favorite songs for a user
    public List<Integer> getFavoriteSongIds(int userId) {
        List<Integer> songIds = new ArrayList<>();
        String sql = "SELECT song_id FROM favorites WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                songIds.add(rs.getInt("song_id"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return songIds;
    }
}
