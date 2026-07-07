package ui;

import model.Transaction;
import model.User;
import service.WalletService;
import util.InputUtil;
import util.SessionManager;

import java.util.List;

public class UserMenu {
    private WalletService walletService;

    public UserMenu() {
        walletService = new WalletService();
    }

    public void show(User user) {
        while (true) {
            System.out.println("\n===============================");
            System.out.println("       USER DASHBOARD");
            System.out.println("===============================");
            System.out.println("1. Check Balance");
            System.out.println("2. Add Money");
            System.out.println("3. Send Money");
            System.out.println("4. Cash Out");
            System.out.println("5. Transaction History");
            System.out.println("6. Logout");

            int choice = InputUtil.getIntInput("Enter choice: ");

            switch (choice) {
                case 1:
                    checkBalance(user);
                    break;
                case 2:
                    addMoney(user);
                    break;
                case 3:
                    sendMoney(user);
                    break;
                case 4:
                    cashOut(user);
                    break;
                case 5:
                    showTransactionHistory(user);
                    break;
                case 6:
                    SessionManager.clearSession();
                    System.out.println("Logged out successfully.");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void checkBalance(User user) {
        double balance = walletService.checkBalance(user.getPhone());
        System.out.println("Current Balance: " + balance + " Tk");
    }

    private void addMoney(User user) {
        double amount = InputUtil.getDoubleInput("Enter amount to add: ");
        boolean success = walletService.addMoney(user.getPhone(), amount);

        if (success) {
            System.out.println("Money added successfully!");
        } else {
            System.out.println("Failed to add money.");
        }
    }

    private void sendMoney(User user) {
        String receiverPhone = InputUtil.getStringInput("Enter receiver phone: ");
        double amount = InputUtil.getDoubleInput("Enter amount: ");

        boolean success = walletService.sendMoney(user.getPhone(), receiverPhone, amount);

        if (success) {
            System.out.println("Money sent successfully!");
        } else {
            System.out.println("Send money failed!");
        }
    }

    private void cashOut(User user) {
        double amount = InputUtil.getDoubleInput("Enter amount to cash out: ");
        boolean success = walletService.cashOut(user.getPhone(), amount);

        if (success) {
            System.out.println("Cash out successful!");
        } else {
            System.out.println("Cash out failed!");
        }
    }

    private void showTransactionHistory(User user) {
        List<Transaction> transactions = walletService.getTransactionHistory(user.getPhone());

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n--- Transaction History ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}
