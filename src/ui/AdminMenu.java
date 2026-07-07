package ui;

import model.Admin;
import model.Transaction;
import model.User;
import service.AdminService;
import util.InputUtil;

import java.util.List;

public class AdminMenu {
    private AdminService adminService;

    public AdminMenu() {
        adminService = new AdminService();
    }

    public void show(Admin admin) {
        while (true) {
            System.out.println("\n===============================");
            System.out.println("       ADMIN DASHBOARD");
            System.out.println("===============================");
            System.out.println("1. View All Users");
            System.out.println("2. View All Transactions");
            System.out.println("3. Search User by Phone");
            System.out.println("4. Logout");

            int choice = InputUtil.getIntInput("Enter choice: ");

            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    viewAllTransactions();
                    break;
                case 3:
                    searchUser();
                    break;
                case 4:
                    System.out.println("Admin logged out.");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void viewAllUsers() {
        List<User> users = adminService.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        System.out.println("\n--- All Users ---");
        for (User user : users) {
            System.out.println(user);
        }
    }

    private void viewAllTransactions() {
        List<Transaction> transactions = adminService.getAllTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private void searchUser() {
        String phone = InputUtil.getStringInput("Enter phone number to search: ");
        User user = adminService.searchUser(phone);

        if (user != null) {
            System.out.println("User Found:");
            System.out.println(user);
        } else {
            System.out.println("User not found.");
        }
    }
}
