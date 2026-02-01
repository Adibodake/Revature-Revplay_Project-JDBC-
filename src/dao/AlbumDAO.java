package dao;

import model.Album;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AlbumDAO {

    // Add new album
    public boolean addAlbum(Album album) {
        String sql = "INSERT INTO albums(title, artist_id, release_date) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, album.getTitle());
            ps.setInt(2, album.getArtistId());
            ps.setDate(3, java.sql.Date.valueOf(album.getReleaseDate()));

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
