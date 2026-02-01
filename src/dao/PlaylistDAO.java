//package dao;
//
//import model.Playlist;
//import util.DBConnection;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class PlaylistDAO {
//
//    // Create a new playlist
//    public boolean createPlaylist(Playlist playlist) {
//        String sql = "INSERT INTO playlists(user_id, name, description, is_public) VALUES (?, ?, ?, ?)";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//
//            ps.setInt(1, playlist.getUserId());
//            ps.setString(2, playlist.getName());
//            ps.setString(3, playlist.getDescription());
//            ps.setBoolean(4, playlist.isPublic());
//
//            int row = ps.executeUpdate();
//
//            if (row > 0) {
//                ResultSet rs = ps.getGeneratedKeys();
//                if (rs.next()) {
//                    playlist.setPlaylistId(rs.getInt(1));
//                }
//                return true;
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    // Get all playlists of a user
//    public List<Playlist> getUserPlaylists(int userId) {
//        List<Playlist> playlists = new ArrayList<>();
//        String sql = "SELECT * FROM playlists WHERE user_id = ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                Playlist p = new Playlist();
//                p.setPlaylistId(rs.getInt("playlist_id"));
//                p.setUserId(rs.getInt("user_id"));
//                p.setName(rs.getString("name"));
//                p.setDescription(rs.getString("description"));
//                p.setPublic(rs.getBoolean("is_public"));
//                playlists.add(p);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return playlists;
//    }
//
//    // Add song to playlist
//    public boolean addSongToPlaylist(int playlistId, int songId) {
//        String sql = "INSERT INTO playlist_songs(playlist_id, song_id) VALUES (?, ?)";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, playlistId);
//            ps.setInt(2, songId);
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Remove song from playlist
//    public boolean removeSongFromPlaylist(int playlistId, int songId) {
//        String sql = "DELETE FROM playlist_songs WHERE playlist_id = ? AND song_id = ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, playlistId);
//            ps.setInt(2, songId);
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}

//
//package dao;
//
//import model.Playlist;
//import util.DBConnection;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class PlaylistDAO {
//
//    public boolean createPlaylist(Playlist p) {
//        String sql = "INSERT INTO playlists (user_id, name, description, is_public) VALUES (?, ?, ?, ?)";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//
//            ps.setInt(1, p.getUserId());
//            ps.setString(2, p.getName());
//            ps.setString(3, p.getDescription());
//            ps.setBoolean(4, p.isPublic());
//
//            ps.executeUpdate();
//
//            ResultSet rs = ps.getGeneratedKeys();
//            if (rs.next()) {
//                p.setPlaylistId(rs.getInt(1));
//            }
//            return true;
//
//        } catch (SQLException e) {
//            return false;
//        }
//    }
//
//    public List<Playlist> getUserPlaylists(int userId) {
//        List<Playlist> list = new ArrayList<>();
//        String sql = "SELECT * FROM playlists WHERE user_id=?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                Playlist p = new Playlist();
//                p.setPlaylistId(rs.getInt("playlist_id"));
//                p.setName(rs.getString("name"));
//                p.setDescription(rs.getString("description"));
//                p.setPublic(rs.getBoolean("is_public"));
//                list.add(p);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//
//    public boolean addSongToPlaylist(int playlistId, int songId) {
//        String sql = "INSERT INTO playlist_songs (playlist_id, song_id) VALUES (?, ?)";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, playlistId);
//            ps.setInt(2, songId);
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            return false;
//        }
//    }
//
//    public boolean removeSongFromPlaylist(int playlistId, int songId) {
//        String sql = "DELETE FROM playlist_songs WHERE playlist_id=? AND song_id=?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, playlistId);
//            ps.setInt(2, songId);
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            return false;
//        }
//    }
//
//    // ✅ Search playlists
//    public List<Playlist> searchPlaylists(String keyword) {
//        List<Playlist> list = new ArrayList<>();
//        String sql = "SELECT * FROM playlists WHERE is_public=1 AND name LIKE ?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, "%" + keyword + "%");
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                Playlist p = new Playlist();
//                p.setPlaylistId(rs.getInt("playlist_id"));
//                p.setName(rs.getString("name"));
//                p.setDescription(rs.getString("description"));
//                p.setPublic(true);
//                list.add(p);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//}


package dao;

import model.Playlist;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO {

    // ================= CREATE PLAYLIST =================
    public boolean createPlaylist(Playlist p) {
        String sql = "INSERT INTO playlists (user_id, name, description, is_public) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, p.getUserId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDescription());
            ps.setBoolean(4, p.isPublic());

            int rows = ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setPlaylistId(rs.getInt(1));
            }

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ createPlaylist error: " + e.getMessage());
            return false;
        }
    }

    // ================= GET USER PLAYLISTS =================
    public List<Playlist> getUserPlaylists(int userId) {
        List<Playlist> list = new ArrayList<>();
        String sql = "SELECT * FROM playlists WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Playlist p = new Playlist();
                    p.setPlaylistId(rs.getInt("playlist_id"));
                    p.setUserId(rs.getInt("user_id"));
                    p.setName(rs.getString("name"));
                    p.setDescription(rs.getString("description"));
                    p.setPublic(rs.getBoolean("is_public"));
                    list.add(p);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getUserPlaylists error: " + e.getMessage());
        }
        return list;
    }

    // ================= OWNER CHECK =================
    public boolean isOwner(int userId, int playlistId) {
        String sql = "SELECT 1 FROM playlists WHERE playlist_id=? AND user_id=? LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, playlistId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("❌ isOwner error: " + e.getMessage());
            return false;
        }
    }

    // ================= DUPLICATE CHECK =================
    public boolean existsSongInPlaylist(int playlistId, int songId) {
        String sql = "SELECT 1 FROM playlist_songs WHERE playlist_id=? AND song_id=? LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, playlistId);
            ps.setInt(2, songId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("❌ existsSongInPlaylist error: " + e.getMessage());
            return false;
        }
    }

    // ================= ADD SONG TO PLAYLIST =================
    public boolean addSongToPlaylist(int playlistId, int songId) {
        if (existsSongInPlaylist(playlistId, songId)) {
            System.out.println("ℹ️ Song already exists in playlist.");
            return false;
        }

        String sql = "INSERT INTO playlist_songs (playlist_id, song_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, playlistId);
            ps.setInt(2, songId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ addSongToPlaylist error: " + e.getMessage());
            return false;
        }
    }

    // ================= REMOVE SONG FROM PLAYLIST =================
    public boolean removeSongFromPlaylist(int playlistId, int songId) {
        String sql = "DELETE FROM playlist_songs WHERE playlist_id=? AND song_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, playlistId);
            ps.setInt(2, songId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ removeSongFromPlaylist error: " + e.getMessage());
            return false;
        }
    }

    // ================= VIEW PLAYLIST SONG IDS =================
    public List<Integer> getPlaylistSongIds(int playlistId) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT song_id FROM playlist_songs WHERE playlist_id=? ORDER BY added_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, playlistId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ids.add(rs.getInt("song_id"));
            }

        } catch (SQLException e) {
            System.out.println("❌ getPlaylistSongIds error: " + e.getMessage());
        }
        return ids;
    }

    // ================= UPDATE PLAYLIST =================
    public boolean updatePlaylist(int playlistId, String name, String desc, boolean isPublic) {
        String sql = "UPDATE playlists SET name=?, description=?, is_public=? WHERE playlist_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, desc);
            ps.setBoolean(3, isPublic);
            ps.setInt(4, playlistId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ updatePlaylist error: " + e.getMessage());
            return false;
        }
    }

    // ================= DELETE PLAYLIST =================
    public boolean deletePlaylist(int playlistId) {

        String deleteSongs = "DELETE FROM playlist_songs WHERE playlist_id=?";
        String deletePlaylist = "DELETE FROM playlists WHERE playlist_id=?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(deleteSongs);
                 PreparedStatement ps2 = con.prepareStatement(deletePlaylist)) {

                ps1.setInt(1, playlistId);
                ps1.executeUpdate();

                ps2.setInt(1, playlistId);
                int rows = ps2.executeUpdate();

                con.commit();
                return rows > 0;

            } catch (SQLException e) {
                con.rollback();
                System.out.println("❌ deletePlaylist failed: " + e.getMessage());
                return false;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("❌ deletePlaylist DB error: " + e.getMessage());
            return false;
        }
    }

    // ================= VIEW PUBLIC PLAYLISTS (OTHER USERS) =================
    public List<Playlist> getPublicPlaylists(String keyword, int excludeUserId) {
        List<Playlist> list = new ArrayList<>();

        String sql = """
                SELECT * FROM playlists
                WHERE is_public=1 AND user_id <> ? AND name LIKE ?
                ORDER BY playlist_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, excludeUserId);
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Playlist p = new Playlist();
                    p.setPlaylistId(rs.getInt("playlist_id"));
                    p.setUserId(rs.getInt("user_id"));
                    p.setName(rs.getString("name"));
                    p.setDescription(rs.getString("description"));
                    p.setPublic(rs.getBoolean("is_public"));
                    list.add(p);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ getPublicPlaylists error: " + e.getMessage());
        }
        return list;
    }
}
