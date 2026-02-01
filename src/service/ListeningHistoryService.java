//package service;
//
//import dao.ListeningHistoryDAO;
//
//import java.util.List;
//
//public class ListeningHistoryService {
//
//    private ListeningHistoryDAO historyDAO = new ListeningHistoryDAO();
//
//    public boolean addHistory(int userId, int songId) {
//        return historyDAO.addHistory(userId, songId);
//    }
//
//    public List<Integer> getHistory(int userId) {
//        return historyDAO.getHistory(userId);
//    }
//}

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
//    public boolean addHistory(int userId, int songId) {
//        return historyDAO.addHistory(userId, songId);
//    }
//
//    public List<Integer> getHistory(int userId) {
//        return historyDAO.getHistory(userId);
//    }
//}
//


package service;

import dao.ListeningHistoryDAO;

import java.util.List;

public class ListeningHistoryService {

    private final ListeningHistoryDAO historyDAO = new ListeningHistoryDAO();

    // Add song to history (also updates recently played)
    public boolean addHistory(int userId, int songId) {
        return historyDAO.addHistory(userId, songId);
    }

    // Get full listening history
    public List<Integer> getHistory(int userId) {
        return historyDAO.getHistory(userId);
    }

    // Get last 5 recently played songs
    public List<Integer> getRecentlyPlayed(int userId) {
        return historyDAO.getRecentlyPlayed(userId, 5);
    }
}
