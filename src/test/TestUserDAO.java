//package test;
//
//import dao.UserDAO;
//import model.User;
//
//public class TestUserDAO {
//    public static void main(String[] args) {
//        UserDAO dao = new UserDAO();
//
//        User user = new User();
//        user.setName("Aditya");
//        user.setEmail("aditya@test.com");
//        user.setPassword("123");
//        user.setRole("USER");
//
//        if(dao.registerUser(user)) System.out.println("User registered successfully!");
//
//        User login = dao.login("aditya@test.com", "123");
//        if(login != null) System.out.println("Login success: " + login.getName());
//        else System.out.println("Login failed!");
//    }
//}
package test;

import dao.UserDAO;
import model.User;

public class TestUserDAO {
    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        User user = new User();
        user.setName("Aditya");
        user.setEmail("aditya@test.com");
        user.setPassword("123");
        user.setRole("USER");

        // REGISTER
        int userId = dao.registerUser(user);

        if (userId > 0) {
            System.out.println("✅ User registered successfully! User ID: " + userId);
        } else {
            System.out.println("❌ User registration failed!");
        }

        // LOGIN
        User login = dao.login("aditya@test.com", "123");

        if (login != null) {
            System.out.println("✅ Login success: " + login.getName());
        } else {
            System.out.println("❌ Login failed!");
        }
    }
}

