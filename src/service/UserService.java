////package service;
////
////import dao.UserDAO;
////import model.User;
////
////public class UserService {
////    private UserDAO userDAO = new UserDAO();
////
////    // Register user
////    public boolean register(User user) {
////        // Optional: add validation here (email format, password length)
////        return userDAO.registerUser(user);
////    }
////
////    // Login user
////    public User login(String email, String password) {
////        return userDAO.login(email, password);
////    }
////}
////package service;
////
////import dao.UserDAO;
////import model.User;
////
////public class UserService {
////
////    private UserDAO userDAO = new UserDAO();
////
////    // ================= REGISTER USER =================
////    // Returns generated user_id, -1 if failed
////    public int register(User user) {
////
////        // Optional validations (you can expand later)
////        if (user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
////            return -1;
////        }
////
////        return userDAO.registerUser(user);
////    }
////
////    // ================= LOGIN USER =================
////    public User login(String email, String password) {
////        return userDAO.login(email, password);
////    }
////}
////
//
//package service;
//
//import dao.ArtistDAO;
//import dao.UserDAO;
//import model.User;
//
//public class UserService {
//
//    private UserDAO userDAO = new UserDAO();
//    private ArtistDAO artistDAO = new ArtistDAO();
//
//    // ================= REGISTER USER / ARTIST =================
//    // Returns true if registration successful
//    public boolean register(User user, String bio, String genre, String socialLinks) {
//
//        // Basic validation
//        if (user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
//            return false;
//        }
//
//        // Step 1: insert into users table
//        int userId = userDAO.registerUser(user);
//        if (userId <= 0) return false;
//
//        // Step 2: if ARTIST → insert into artists table
//        if ("ARTIST".equalsIgnoreCase(user.getRole())) {
//            return artistDAO.addArtist(userId, bio, genre, socialLinks);
//        }
//
//        return true; // normal USER registration
//    }
//
//    // ================= LOGIN USER =================
//    public User login(String email, String password) {
//        return userDAO.login(email, password);
//    }
//}
//package service;
//
//import dao.UserDAO;
//import model.User;
//
//public class UserService {
//
//    private UserDAO userDAO = new UserDAO();
//
//    // ================= REGISTER USER =================
//    // Returns generated user_id, -1 if failed
//    public int register(User user) {
//
//        // Optional validations (you can expand later)
//        if (user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
//            return -1;
//        }
//
//        // Call DAO to insert user and get generated user_id
//        return userDAO.registerUser(user);
//    }
//
//    // ================= LOGIN USER =================
//    public User login(String email, String password) {
//        return userDAO.login(email, password);
//    }
//}


package service;

import dao.UserDAO;
import model.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    // ================= REGISTER USER =================
    // Returns generated user_id, -1 if failed
    public int register(User user) {

        // Basic validations
        if (user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
            return -1;
        }

        // Check if email already exists
        if (userDAO.emailExists(user.getEmail())) {
            return -1;
        }

        // Default role handling
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        return userDAO.registerUser(user);
    }

    // ================= LOGIN USER =================
    public User login(String email, String password) {
        return userDAO.login(email, password);
    }

    // ================= BECOME ARTIST =================
    public boolean becomeArtist(User user) {

        // Only USER can become ARTIST
        if (!"USER".equalsIgnoreCase(user.getRole())) {
            return false;
        }

        boolean updated = userDAO.upgradeToArtist(user.getUserId());

        if (updated) {
            user.setRole("ARTIST"); // update session object
            return true;
        }

        return false;
    }
}
