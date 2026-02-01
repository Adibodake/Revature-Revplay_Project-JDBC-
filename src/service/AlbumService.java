package service;

import dao.AlbumDAO;
import model.Album;

public class AlbumService {

    private AlbumDAO albumDAO = new AlbumDAO();

    public boolean addAlbum(Album album) {
        // Optional: you can validate album title, artistId, releaseDate here
        return albumDAO.addAlbum(album);
    }
}
