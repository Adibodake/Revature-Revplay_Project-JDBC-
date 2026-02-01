//package dao;
//
//import util.DBConnection;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class ListeningHistoryDAO {
//
//    // Add a song to listening history
//    public boolean addHistory(int userId, int songId) {
//        String sql = "INSERT INTO listening_history(user_id, song_id) VALUES (?, ?)";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setInt(2, songId);
//
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Get listening history of a user (most recent first)
//    public List<Integer> getHistory(int userId) {
//        List<Integer> songIds = new ArrayList<>();
//        String sql = "SELECT song_id FROM listening_history WHERE user_id = ? ORDER BY played_at DESC";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                songIds.add(rs.getInt("song_id"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return songIds;
//    }
//}
//
//package dao;
//
//import util.DBConnection;
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class ListeningHistoryDAO {
//
//    // Add a song to listening history
//    public boolean addHistory(int userId, int songId) {
//        String sql = "INSERT INTO listening_history(user_id, song_id, played_at) VALUES (?, ?, NOW())";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setInt(2, songId);
//
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Get listening history of a user (most recent first)
//    public List<Integer> getHistory(int userId) {
//        List<Integer> songIds = new ArrayList<>();
//        String sql = "SELECT song_id FROM listening_history WHERE user_id = ? ORDER BY played_at DESC";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                songIds.add(rs.getInt("song_id"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return songIds;
//    }
//
//    // Get recently played songs (latest 5)
//    public List<Integer> getRecentlyPlayed(int userId) {
//        List<Integer> songIds = new ArrayList<>();
//        String sql = "SELECT song_id FROM listening_history WHERE user_id = ? ORDER BY played_at DESC LIMIT 5";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                songIds.add(rs.getInt("song_id"));
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return songIds;
//    }
//}

//package dao;
//
//import util.DBConnection;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class ListeningHistoryDAO {
//
//    // Add a song to listening history
//    public boolean addHistory(int userId, int songId) {
//        String sql = "INSERT INTO listening_history(user_id, song_id) VALUES (?, ?)";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setInt(2, songId);
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Get full listening history of a user (most recent first)
//    public List<Integer> getHistory(int userId) {
//        List<Integer> songIds = new ArrayList<>();
//        String sql = "SELECT song_id FROM listening_history WHERE user_id = ? ORDER BY played_at DESC";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                songIds.add(rs.getInt("song_id"));
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return songIds;
//    }
//
//    // ✅ Get recently played songs (limit last 5)
//    public List<Integer> getRecentlyPlayed(int userId, int limit) {
//        List<Integer> songIds = new ArrayList<>();
//        String sql = "SELECT song_id FROM recently_played WHERE user_id = ? ORDER BY played_at DESC LIMIT ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setInt(2, limit);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                songIds.add(rs.getInt("song_id"));
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return songIds;
//    }
//}

//
//package service;
//
//import dao.ListeningHistoryDAO;
//
//import java.util.List;
//
//public class ListeningHistoryService {
//
//    private final ListeningHistoryDAO historyDAO = new ListeningHistoryDAO();
//
//    // Add song to history
//    public boolean addHistory(int userId, int songId) {
//        return historyDAO.addHistory(userId, songId);
//    }
//
//    // Get full listening history
//    public List<Integer> getHistory(int userId) {
//        return historyDAO.getHistory(userId);
//    }
//
//    // ✅ Get last 5 recently played songs
//    public List<Integer> getRecentlyPlayed(int userId) {
//        return historyDAO.getRecentlyPlayed(userId, 5);
//    }
//}
//
//package dao;
//
//import util.DBConnection;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class ListeningHistoryDAO {
//
//    // Add a song to listening history and recently played
//    public boolean addHistory(int userId, int songId) {
//        String insertHistory = "INSERT INTO listening_history(user_id, song_id) VALUES (?, ?)";
//        String insertRecent = "INSERT INTO recently_played(user_id, song_id) VALUES (?, ?)";
//        try (Connection con = DBConnection.getConnection()) {
//
//            // Insert into listening_history
//            try (PreparedStatement ps1 = con.prepareStatement(insertHistory)) {
//                ps1.setInt(1, userId);
//                ps1.setInt(2, songId);
//                ps1.executeUpdate();
//            }
//
//            // Insert into recently_played
//            try (PreparedStatement ps2 = con.prepareStatement(insertRecent)) {
//                ps2.setInt(1, userId);
//                ps2.setInt(2, songId);
//                ps2.executeUpdate();
//            }
//
//            return true;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    // Get full listening history (most recent first)
//    public List<Integer> getHistory(int userId) {
//        List<Integer> list = new ArrayList<>();
//        String sql = "SELECT song_id FROM listening_history WHERE user_id=? ORDER BY played_at DESC";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(rs.getInt("song_id"));
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//
//    // Get last N recently played songs
//    public List<Integer> getRecentlyPlayed(int userId, int limit) {
//        List<Integer> list = new ArrayList<>();
//        String sql = "SELECT song_id FROM recently_played WHERE user_id=? ORDER BY played_at DESC LIMIT ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, userId);
//            ps.setInt(2, limit);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(rs.getInt("song_id"));
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//}

package dao;

import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ListeningHistoryDAO {

    // ✅ MAIN: Play song (history + recent + playcount + stats) in ONE transaction
    public boolean playSong(int userId, int songId) {

        String insertHistory = "INSERT INTO listening_history(user_id, song_id) VALUES (?, ?)";

        // ✅ Works even without UNIQUE key: delete then insert (no duplicates)
        String deleteRecent = "DELETE FROM recently_played WHERE user_id = ? AND song_id = ?";
        String insertRecent = "INSERT INTO recently_played(user_id, song_id, played_at) VALUES (?, ?, NOW())";

        String incPlayCount = "UPDATE songs SET play_count = play_count + 1 WHERE song_id = ?";

        String ensureStats = "INSERT INTO song_statistics(song_id, total_plays, total_favorites) " +
                "VALUES (?, 0, 0) ON DUPLICATE KEY UPDATE song_id = song_id";
        String incTotalPlays = "UPDATE song_statistics SET total_plays = total_plays + 1 WHERE song_id = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement psHist = con.prepareStatement(insertHistory);
                 PreparedStatement psDelRecent = con.prepareStatement(deleteRecent);
                 PreparedStatement psInsRecent = con.prepareStatement(insertRecent);
                 PreparedStatement psIncPlay = con.prepareStatement(incPlayCount);
                 PreparedStatement psEnsureStats = con.prepareStatement(ensureStats);
                 PreparedStatement psIncStats = con.prepareStatement(incTotalPlays)) {

                // 1) history insert
                psHist.setInt(1, userId);
                psHist.setInt(2, songId);
                psHist.executeUpdate();

                // 2) recently played (remove old then insert new)
                psDelRecent.setInt(1, userId);
                psDelRecent.setInt(2, songId);
                psDelRecent.executeUpdate();

                psInsRecent.setInt(1, userId);
                psInsRecent.setInt(2, songId);
                psInsRecent.executeUpdate();

                // 3) update play_count
                psIncPlay.setInt(1, songId);
                psIncPlay.executeUpdate();

                // 4) update statistics total_plays
                psEnsureStats.setInt(1, songId);
                psEnsureStats.executeUpdate();

                psIncStats.setInt(1, songId);
                psIncStats.executeUpdate();

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                System.out.println("❌ playSong transaction failed: " + e.getMessage());
                return false;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("❌ DB error: " + e.getMessage());
            return false;
        }
    }

    // keep old name to avoid breaking other code
    public boolean addHistory(int userId, int songId) {
        return playSong(userId, songId);
    }

    public List<Integer> getHistory(int userId) {
        List<Integer> list = new ArrayList<>();
        String sql = "SELECT song_id FROM listening_history WHERE user_id=? ORDER BY played_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rs.getInt("song_id"));
            }

        } catch (SQLException e) {
            System.out.println("❌ getHistory error: " + e.getMessage());
        }
        return list;
    }

    public List<Integer> getRecentlyPlayed(int userId, int limit) {
        List<Integer> list = new ArrayList<>();
        String sql = "SELECT song_id FROM recently_played WHERE user_id=? ORDER BY played_at DESC LIMIT ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rs.getInt("song_id"));
            }

        } catch (SQLException e) {
            System.out.println("❌ getRecentlyPlayed error: " + e.getMessage());
        }
        return list;
    }
}
