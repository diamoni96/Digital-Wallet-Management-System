package service;

import dao.AdminDAO;
import dao.UserDAO;
import model.Admin;
import model.User;
import util.ValidationUti;

public class AuthService {
    private UserDAO userDAO;
    private AdminDAO adminDAO;

    public AuthService() {
        userDAO = new UserDAO();
        adminDAO = new AdminDAO();
    }

    public boolean register(String name, String phone, String pin) {
        if (!ValidationUti.isValidPhone(phone)) {
            System.out.println("Invalid phone number!");
            return false;
        }

        if (!ValidationUti.isValidPin(pin)) {
            System.out.println("PIN must be 4 digits.");
            return false;
        }

        User existingUser = userDAO.getUserByPhone(phone);
        if (existingUser != null) {
            System.out.println("Phone number already exists!");
            return false;
        }

        User user = new User(name, phone, pin, 0.0);
        return userDAO.registerUser(user);
    }

    public User login(String phone, String pin) {
        return userDAO.login(phone, pin);
    }

    public Admin adminLogin(String username, String password) {
        return adminDAO.login(username, password);
    }
}
