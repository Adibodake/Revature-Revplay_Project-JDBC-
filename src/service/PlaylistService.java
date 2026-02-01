//package service;
//
//import dao.PlaylistDAO;
//import model.Playlist;
//
//import java.util.List;
//
//public class PlaylistService {
//
//    private PlaylistDAO playlistDAO = new PlaylistDAO();
//
//    public boolean createPlaylist(Playlist playlist) {
//        return playlistDAO.createPlaylist(playlist);
//    }
//
//    public List<Playlist> getUserPlaylists(int userId) {
//        return playlistDAO.getUserPlaylists(userId);
//    }
//
//    public boolean addSongToPlaylist(int playlistId, int songId) {
//        return playlistDAO.addSongToPlaylist(playlistId, songId);
//    }
//
//    public boolean removeSongFromPlaylist(int playlistId, int songId) {
//        return playlistDAO.removeSongFromPlaylist(playlistId, songId);
//    }
//}

//
//package service;
//
//import dao.PlaylistDAO;
//import model.Playlist;
//
//import java.util.List;
//
//public class PlaylistService {
//
//    private final PlaylistDAO playlistDAO = new PlaylistDAO();
//
//    // ✅ Create playlist
//    public boolean createPlaylist(Playlist playlist) {
//        return playlistDAO.createPlaylist(playlist);
//    }
//
//    // ✅ Get user's playlists
//    public List<Playlist> getUserPlaylists(int userId) {
//        return playlistDAO.getUserPlaylists(userId);
//    }
//
//    // ✅ Add song to playlist
//    public boolean addSongToPlaylist(int playlistId, int songId) {
//        return playlistDAO.addSongToPlaylist(playlistId, songId);
//    }
//
//    // ✅ Remove song from playlist
//    public boolean removeSongFromPlaylist(int playlistId, int songId) {
//        return playlistDAO.removeSongFromPlaylist(playlistId, songId);
//    }
//
//    // ✅ Search public playlists
//    public List<Playlist> searchPlaylists(String keyword) {
//        return playlistDAO.searchPlaylists(keyword);
//    }
//}


package service;

import dao.PlaylistDAO;
import model.Playlist;

import java.util.List;

public class PlaylistService {

    private final PlaylistDAO playlistDAO = new PlaylistDAO();

    public boolean createPlaylist(Playlist playlist) {
        return playlistDAO.createPlaylist(playlist);
    }

    public List<Playlist> getUserPlaylists(int userId) {
        return playlistDAO.getUserPlaylists(userId);
    }

    // ✅ owner check + add song
    public boolean addSongToPlaylist(int userId, int playlistId, int songId) {
        if (!playlistDAO.isOwner(userId, playlistId)) {
            System.out.println("❌ You can edit only your playlists.");
            return false;
        }
        return playlistDAO.addSongToPlaylist(playlistId, songId);
    }

    // ✅ owner check + remove song
    public boolean removeSongFromPlaylist(int userId, int playlistId, int songId) {
        if (!playlistDAO.isOwner(userId, playlistId)) {
            System.out.println("❌ You can edit only your playlists.");
            return false;
        }
        return playlistDAO.removeSongFromPlaylist(playlistId, songId);
    }

    // ✅ view playlist songs
    public List<Integer> getPlaylistSongIds(int playlistId) {
        return playlistDAO.getPlaylistSongIds(playlistId);
    }

    // ✅ update playlist
    public boolean updatePlaylist(int userId, int playlistId, String name, String desc, boolean isPublic) {
        if (!playlistDAO.isOwner(userId, playlistId)) {
            System.out.println("❌ You can update only your playlists.");
            return false;
        }
        return playlistDAO.updatePlaylist(playlistId, name, desc, isPublic);
    }

    // ✅ delete playlist
    public boolean deletePlaylist(int userId, int playlistId) {
        if (!playlistDAO.isOwner(userId, playlistId)) {
            System.out.println("❌ You can delete only your playlists.");
            return false;
        }
        return playlistDAO.deletePlaylist(playlistId);
    }

    // ✅ view public playlists by keyword
    public List<Playlist> getPublicPlaylists(String keyword, int excludeUserId) {
        return playlistDAO.getPublicPlaylists(keyword, excludeUserId);
    }
}
