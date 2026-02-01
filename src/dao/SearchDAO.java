package dao;

import model.Song;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SearchDAO {

    // 🔍 Search Songs
    public List<Song> searchSongs(String keyword) {
        List<Song> songs = new ArrayList<>();
        String sql = """
                SELECT song_id, title, genre, play_count 
                FROM songs 
                WHERE title LIKE ? OR genre LIKE ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Song s = new Song();
                s.setSongId(rs.getInt("song_id"));
                s.setTitle(rs.getString("title"));
                s.setGenre(rs.getString("genre"));
                s.setPlayCount(rs.getInt("play_count"));
                songs.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return songs;
    }

    // 🔍 Search Artists
    public List<String> searchArtists(String keyword) {
        List<String> artists = new ArrayList<>();
        String sql = """
                SELECT u.name 
                FROM artists a 
                JOIN users u ON a.user_id = u.user_id
                WHERE u.name LIKE ? OR a.genre LIKE ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                artists.add(rs.getString("name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return artists;
    }

    // 🔍 Search Albums
    public List<String> searchAlbums(String keyword) {
        List<String> albums = new ArrayList<>();
        String sql = "SELECT title FROM albums WHERE title LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                albums.add(rs.getString("title"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return albums;
    }
}
