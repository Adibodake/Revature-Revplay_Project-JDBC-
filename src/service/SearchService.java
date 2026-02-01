package service;

import dao.SearchDAO;
import model.Song;

import java.util.List;

public class SearchService {

    private final SearchDAO searchDAO = new SearchDAO();

    public List<Song> searchSongs(String keyword) {
        return searchDAO.searchSongs(keyword);
    }

    public List<String> searchArtists(String keyword) {
        return searchDAO.searchArtists(keyword);
    }

    public List<String> searchAlbums(String keyword) {
        return searchDAO.searchAlbums(keyword);
    }
}
