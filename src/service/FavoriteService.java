//package service;
//
//import dao.FavoriteDAO;
//import java.util.List;
//
//public class FavoriteService {
//
//    private FavoriteDAO favoriteDAO = new FavoriteDAO();
//
//    public boolean addFavorite(int userId, int songId) {
//        return favoriteDAO.addFavorite(userId, songId);
//    }
//
//    public boolean removeFavorite(int userId, int songId) {
//        return favoriteDAO.removeFavorite(userId, songId);
//    }
//
//    public List<Integer> getFavoriteSongIds(int userId) {
//        return favoriteDAO.getFavoriteSongIds(userId);
//    }
//}


package service;

import dao.FavoriteDAO;

import java.util.List;

public class FavoriteService {

    private final FavoriteDAO favoriteDAO = new FavoriteDAO();

    public boolean addFavorite(int userId, int songId) {
        return favoriteDAO.addFavorite(userId, songId);
    }

    public boolean removeFavorite(int userId, int songId) {
        return favoriteDAO.removeFavorite(userId, songId);
    }

    public List<Integer> getFavoriteSongIds(int userId) {
        return favoriteDAO.getFavoriteSongIds(userId);
    }
}

