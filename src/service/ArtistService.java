//package service;
//
//import dao.ArtistDAO;
//import model.Artist;
//
//public class ArtistService {
//
//    private ArtistDAO artistDAO = new ArtistDAO();
//
//    // Add a new artist, returns generated artist_id or -1 if failed
//    public int addArtist(int userId, String bio, String genre, String socialLinks) {
//        if (userId <= 0) return -1; // validation
//        return artistDAO.addArtist(userId, bio, genre, socialLinks);
//    }
//
//    // Get artist details by artistId
//    public Artist getArtistById(int artistId) {
//        if (artistId <= 0) return null;
//        return artistDAO.getArtistById(artistId);
//    }
//}
//
//package service;
//
//import dao.ArtistDAO;
//import model.Artist;
//
//public class ArtistService {
//
//    private ArtistDAO artistDAO = new ArtistDAO();
//
//    // Register artist
//    public boolean addArtist(Artist artist) {
//        if (artist == null || artist.getUserId() <= 0) return false;
//        // You can add more validations: bio not empty, genre not empty, etc.
//        return artistDAO.addArtist(
//                artist.getUserId(),
//                artist.getBio(),
//                artist.getGenre(),
//                artist.getSocialLinks()
//        );
//    }
//
//    // You can add more artist-related methods here, e.g., updateArtist, getArtistByUserId, etc.
//}
//
//package service;
//
//import dao.ArtistDAO;
//import model.Artist;
//
//public class ArtistService {
//
//    private ArtistDAO artistDAO = new ArtistDAO();
//
//    // Register artist safely
//    public boolean addArtist(Artist artist) {
//        if (artist == null || artist.getUserId() <= 0) return false;
//        return artistDAO.addArtist(
//                artist.getUserId(),
//                artist.getBio(),
//                artist.getGenre(),
//                artist.getSocialLinks()
//        );
//    }
//}


package service;

import dao.ArtistDAO;
import model.Artist;

import java.util.List;

public class ArtistService {

    private final ArtistDAO artistDAO = new ArtistDAO();

    // ✅ Create artist profile
    public boolean addArtist(Artist artist) {
        int result = artistDAO.addArtist(
                artist.getUserId(),
                artist.getBio(),
                artist.getGenre(),
                artist.getSocialLinks()
        );
        return result > 0;
    }

    // ✅ Search artists
    public List<Artist> searchArtists(String keyword) {
        return artistDAO.searchArtists(keyword);
    }

    // ✅ Get artist by name
    public Artist getArtistByName(String name) {
        return artistDAO.getArtistByName(name);
    }
}
