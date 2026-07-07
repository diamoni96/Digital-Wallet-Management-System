package ui;

import model.Admin;
import model.User;
import service.AuthService;
import util.InputUtil;
import util.SessionManager;

public class MainMenu {
    private AuthService authService;

    public MainMenu() {
        authService = new AuthService();
    }

    public void start() {
        while (true) {
            System.out.println("\n===============================");
            System.out.println("   DIGITAL WALLET SYSTEM");
            System.out.println("===============================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            int choice = InputUtil.getIntInput("Enter choice: ");

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    userLogin();
                    break;
                case 3:
                    adminLogin();
                    break;
                case 4:
                    System.out.println("Exiting system...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void registerUser() {
        System.out.println("\n--- User Registration ---");
        String name = InputUtil.getStringInput("Enter name: ");
        String phone = InputUtil.getStringInput("Enter phone: ");
        String pin = InputUtil.getStringInput("Enter 4-digit PIN: ");

        boolean success = authService.register(name, phone, pin);

        if (success) {
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed!");
        }
    }

    private void userLogin() {
        System.out.println("\n--- User Login ---");
        String phone = InputUtil.getStringInput("Enter phone: ");
        String pin = InputUtil.getStringInput("Enter PIN: ");

        User user = authService.login(phone, pin);

        if (user != null) {
            System.out.println("Login successful! Welcome, " + user.getName());
            SessionManager.setCurrentUser(user);
            new UserMenu().show(user);
        } else {
            System.out.println("Invalid phone or PIN!");
        }
    }

    private void adminLogin() {
        System.out.println("\n--- Admin Login ---");
        String username = InputUtil.getStringInput("Enter username: ");
        String password = InputUtil.getStringInput("Enter password: ");

        Admin admin = authService.adminLogin(username, password);

        if (admin != null) {
            System.out.println("Admin login successful!");
            new AdminMenu().show(admin);
        } else {
            System.out.println("Invalid admin credentials!");
        }
    }
}
