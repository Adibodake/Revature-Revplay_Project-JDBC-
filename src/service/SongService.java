//
//
//package service;
//
//import dao.SongDAO;
//import model.Song;
//
//import java.util.List;
//
//public class SongService {
//
//    private final SongDAO songDAO = new SongDAO();
//
//    public boolean addSong(Song song) {
//        return songDAO.addSong(song);
//    }
//
//    public List<Song> getAllSongs() {
//        return songDAO.getAllSongs();
//    }
//
//    // ✅ FIXED: order (userId, songId)
//    public boolean playSong(int userId, int songId) {
//        return songDAO.playSong(userId, songId);
//    }
//
//    public List<Song> searchSongs(String keyword) {
//        return songDAO.searchSongs(keyword);
//    }
//
//    public List<Song> getSongsByGenre(String genre) {
//        return songDAO.getSongsByGenre(genre);
//    }
//
//    public List<Song> getSongsByArtist(int artistId) {
//        return songDAO.getSongsByArtist(artistId);
//    }
//
//    public int getArtistIdByUserId(int userId) {
//        return songDAO.getArtistIdByUserId(userId);
//    }
//
//    // ✅ NEW
//    public Song getSongById(int songId) {
//        return songDAO.getSongById(songId);
//    }
//}
//


package service;

import dao.SongDAO;
import model.Song;

import java.util.List;

public class SongService {

    private final SongDAO songDAO = new SongDAO();

    public boolean addSong(Song song) {
        return songDAO.addSong(song);
    }

    public List<Song> getAllSongs() {
        return songDAO.getAllSongs();
    }

    // ✅ FIXED order: (userId, songId)
    public boolean playSong(int userId, int songId) {
        return songDAO.playSong(userId, songId);
    }

    public List<Song> searchSongs(String keyword) {
        return songDAO.searchSongs(keyword);
    }

    public List<Song> getSongsByGenre(String genre) {
        return songDAO.getSongsByGenre(genre);
    }

    public List<Song> getSongsByArtist(int artistId) {
        return songDAO.getSongsByArtist(artistId);
    }

    public int getArtistIdByUserId(int userId) {
        return songDAO.getArtistIdByUserId(userId);
    }

    public Song getSongById(int songId) {
        return songDAO.getSongById(songId);
    }

    // =========================================================
    // ✅ ✅ ✅ NEW: STATISTICS FEATURES
    // =========================================================

    // 🔥 Trending Songs (Top 10)
    public List<Song> getTrendingSongs() {
        return songDAO.getTrendingSongs(10);
    }

    // 🎤 Artist Dashboard: My songs + play count
    public List<Song> getMySongsWithStats(int artistId) {
        return songDAO.getSongsByArtistWithStats(artistId);
    }

    // ❤️ Artist Dashboard: Users who favorited my songs
    public List<String> getUsersWhoFavoritedMySongs(int artistId) {
        return songDAO.getUsersWhoFavoritedMySongs(artistId);
    }
}
