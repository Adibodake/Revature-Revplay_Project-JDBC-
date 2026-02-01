

//
//package dao;
//
//import model.Song;
//import util.DBConnection;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class SongDAO {
//
//    private final ListeningHistoryDAO historyDAO = new ListeningHistoryDAO();
//
//    // ================= ADD SONG =================
//    public boolean addSong(Song song) {
//        String sql = "INSERT INTO songs (title, album_id, artist_id, genre, duration) VALUES (?, ?, ?, ?, ?)";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, song.getTitle());
//            ps.setInt(2, song.getAlbumId());
//            ps.setInt(3, song.getArtistId());
//            ps.setString(4, song.getGenre());
//            ps.setInt(5, song.getDuration());
//
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            System.out.println("❌ addSong error: " + e.getMessage());
//            return false;
//        }
//    }
//
//    // ================= GET ALL SONGS =================
//    public List<Song> getAllSongs() {
//        List<Song> list = new ArrayList<>();
//        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//                Song s = new Song();
//                s.setSongId(rs.getInt("song_id"));
//                s.setTitle(rs.getString("title"));
//                s.setGenre(rs.getString("genre"));
//                s.setDuration(rs.getInt("duration"));
//                s.setPlayCount(rs.getInt("play_count"));
//                list.add(s);
//            }
//
//        } catch (SQLException e) {
//            System.out.println("❌ getAllSongs error: " + e.getMessage());
//        }
//        return list;
//    }
//
//    // ✅ NEW: GET SONG BY ID (used in favorites/history/recently played)
//    public Song getSongById(int songId) {
//        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE song_id=?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, songId);
//
//            try (ResultSet rs = ps.executeQuery()) {
//                if (rs.next()) {
//                    Song s = new Song();
//                    s.setSongId(rs.getInt("song_id"));
//                    s.setTitle(rs.getString("title"));
//                    s.setGenre(rs.getString("genre"));
//                    s.setDuration(rs.getInt("duration"));
//                    s.setPlayCount(rs.getInt("play_count"));
//                    return s;
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println("❌ getSongById error: " + e.getMessage());
//        }
//        return null;
//    }
//
//    // ================= PLAY SONG =================
//    // ✅ IMPORTANT: order is (userId, songId)
//    // ✅ delegates to transaction method (history + recent + playcount + stats)
//    public boolean playSong(int userId, int songId) {
//        return historyDAO.playSong(userId, songId);
//    }
//
//    // ================= SEARCH SONGS =================
//    public List<Song> searchSongs(String keyword) {
//        List<Song> list = new ArrayList<>();
//        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE title LIKE ? OR genre LIKE ?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, "%" + keyword + "%");
//            ps.setString(2, "%" + keyword + "%");
//
//            try (ResultSet rs = ps.executeQuery()) {
//                while (rs.next()) {
//                    Song s = new Song();
//                    s.setSongId(rs.getInt("song_id"));
//                    s.setTitle(rs.getString("title"));
//                    s.setGenre(rs.getString("genre"));
//                    s.setDuration(rs.getInt("duration"));
//                    s.setPlayCount(rs.getInt("play_count"));
//                    list.add(s);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println("❌ searchSongs error: " + e.getMessage());
//        }
//        return list;
//    }
//
//    // ================= BROWSE BY GENRE =================
//    public List<Song> getSongsByGenre(String genre) {
//        List<Song> list = new ArrayList<>();
//        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE genre=?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, genre);
//
//            try (ResultSet rs = ps.executeQuery()) {
//                while (rs.next()) {
//                    Song s = new Song();
//                    s.setSongId(rs.getInt("song_id"));
//                    s.setTitle(rs.getString("title"));
//                    s.setGenre(rs.getString("genre"));
//                    s.setDuration(rs.getInt("duration"));
//                    s.setPlayCount(rs.getInt("play_count"));
//                    list.add(s);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println("❌ getSongsByGenre error: " + e.getMessage());
//        }
//        return list;
//    }
//
//    // ================= BROWSE BY ARTIST =================
//    public List<Song> getSongsByArtist(int artistId) {
//        List<Song> list = new ArrayList<>();
//        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE artist_id=?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, artistId);
//
//            try (ResultSet rs = ps.executeQuery()) {
//                while (rs.next()) {
//                    Song s = new Song();
//                    s.setSongId(rs.getInt("song_id"));
//                    s.setTitle(rs.getString("title"));
//                    s.setGenre(rs.getString("genre"));
//                    s.setDuration(rs.getInt("duration"));
//                    s.setPlayCount(rs.getInt("play_count"));
//                    list.add(s);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println("❌ getSongsByArtist error: " + e.getMessage());
//        }
//        return list;
//    }
//
//    // ================= GET ARTIST ID =================
//    public int getArtistIdByUserId(int userId) {
//        String sql = "SELECT artist_id FROM artists WHERE user_id=?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//
//            try (ResultSet rs = ps.executeQuery()) {
//                if (rs.next()) return rs.getInt("artist_id");
//            }
//
//        } catch (SQLException e) {
//            System.out.println("❌ getArtistIdByUserId error: " + e.getMessage());
//        }
//        return -1;
//    }
//}



package dao;

import model.Song;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongDAO {

    private final ListeningHistoryDAO historyDAO = new ListeningHistoryDAO();

    // ================= ADD SONG =================
    public boolean addSong(Song song) {
        String sql = "INSERT INTO songs (title, album_id, artist_id, genre, duration) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, song.getTitle());
            ps.setInt(2, song.getAlbumId());
            ps.setInt(3, song.getArtistId());
            ps.setString(4, song.getGenre());
            ps.setInt(5, song.getDuration());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ addSong error: " + e.getMessage());
            return false;
        }
    }

    // ================= GET ALL SONGS =================
    public List<Song> getAllSongs() {
        List<Song> list = new ArrayList<>();
        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Song s = new Song();
                s.setSongId(rs.getInt("song_id"));
                s.setTitle(rs.getString("title"));
                s.setGenre(rs.getString("genre"));
                s.setDuration(rs.getInt("duration"));
                s.setPlayCount(rs.getInt("play_count"));
                list.add(s);
            }

        } catch (SQLException e) {
            System.out.println("❌ getAllSongs error: " + e.getMessage());
        }
        return list;
    }

    // ✅ GET SONG BY ID
    public Song getSongById(int songId) {
        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE song_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, songId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Song s = new Song();
                    s.setSongId(rs.getInt("song_id"));
                    s.setTitle(rs.getString("title"));
                    s.setGenre(rs.getString("genre"));
                    s.setDuration(rs.getInt("duration"));
                    s.setPlayCount(rs.getInt("play_count"));
                    return s;
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getSongById error: " + e.getMessage());
        }
        return null;
    }

    // ================= PLAY SONG =================
    // ✅ IMPORTANT: order is (userId, songId)
    public boolean playSong(int userId, int songId) {
        return historyDAO.playSong(userId, songId);
    }

    // ================= SEARCH SONGS =================
    public List<Song> searchSongs(String keyword) {
        List<Song> list = new ArrayList<>();
        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE title LIKE ? OR genre LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Song s = new Song();
                    s.setSongId(rs.getInt("song_id"));
                    s.setTitle(rs.getString("title"));
                    s.setGenre(rs.getString("genre"));
                    s.setDuration(rs.getInt("duration"));
                    s.setPlayCount(rs.getInt("play_count"));
                    list.add(s);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ searchSongs error: " + e.getMessage());
        }
        return list;
    }

    // ================= BROWSE BY GENRE =================
    public List<Song> getSongsByGenre(String genre) {
        List<Song> list = new ArrayList<>();
        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE genre=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, genre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Song s = new Song();
                    s.setSongId(rs.getInt("song_id"));
                    s.setTitle(rs.getString("title"));
                    s.setGenre(rs.getString("genre"));
                    s.setDuration(rs.getInt("duration"));
                    s.setPlayCount(rs.getInt("play_count"));
                    list.add(s);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getSongsByGenre error: " + e.getMessage());
        }
        return list;
    }

    // ================= BROWSE BY ARTIST =================
    public List<Song> getSongsByArtist(int artistId) {
        List<Song> list = new ArrayList<>();
        String sql = "SELECT song_id, title, genre, duration, play_count FROM songs WHERE artist_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, artistId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Song s = new Song();
                    s.setSongId(rs.getInt("song_id"));
                    s.setTitle(rs.getString("title"));
                    s.setGenre(rs.getString("genre"));
                    s.setDuration(rs.getInt("duration"));
                    s.setPlayCount(rs.getInt("play_count"));
                    list.add(s);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getSongsByArtist error: " + e.getMessage());
        }
        return list;
    }

    // ================= GET ARTIST ID =================
    public int getArtistIdByUserId(int userId) {
        String sql = "SELECT artist_id FROM artists WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("artist_id");
            }

        } catch (SQLException e) {
            System.out.println("❌ getArtistIdByUserId error: " + e.getMessage());
        }
        return -1;
    }

    // =========================================================
    // ✅ ✅ ✅ NEW: STATISTICS FEATURES
    // =========================================================

    // 🔥 TRENDING SONGS (Top N by play_count)
    public List<Song> getTrendingSongs(int limit) {
        List<Song> list = new ArrayList<>();
        String sql = "SELECT song_id, title, genre, play_count FROM songs ORDER BY play_count DESC LIMIT ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Song s = new Song();
                    s.setSongId(rs.getInt("song_id"));
                    s.setTitle(rs.getString("title"));
                    s.setGenre(rs.getString("genre"));
                    s.setPlayCount(rs.getInt("play_count"));
                    list.add(s);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getTrendingSongs error: " + e.getMessage());
        }
        return list;
    }

    // 🎤 ARTIST: MY SONGS + PLAY COUNT
    public List<Song> getSongsByArtistWithStats(int artistId) {
        List<Song> list = new ArrayList<>();
        String sql = "SELECT song_id, title, genre, play_count FROM songs WHERE artist_id=? ORDER BY play_count DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, artistId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Song s = new Song();
                    s.setSongId(rs.getInt("song_id"));
                    s.setTitle(rs.getString("title"));
                    s.setGenre(rs.getString("genre"));
                    s.setPlayCount(rs.getInt("play_count"));
                    list.add(s);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getSongsByArtistWithStats error: " + e.getMessage());
        }
        return list;
    }

    // ❤️ ARTIST: USERS WHO FAVORITED MY SONGS
    public List<String> getUsersWhoFavoritedMySongs(int artistId) {
        List<String> users = new ArrayList<>();

        String sql = """
                SELECT DISTINCT u.name
                FROM favorites f
                JOIN songs s ON f.song_id = s.song_id
                JOIN users u ON f.user_id = u.user_id
                WHERE s.artist_id = ?
                ORDER BY u.name
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, artistId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    users.add(rs.getString("name"));
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getUsersWhoFavoritedMySongs error: " + e.getMessage());
        }
        return users;
    }
}
