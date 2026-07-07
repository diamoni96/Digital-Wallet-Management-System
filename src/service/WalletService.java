package service;

import dao.TransactionDAO;
import dao.UserDAO;
import model.Transaction;
import model.User;

import java.time.LocalDateTime;
import java.util.List;

public class WalletService {
    private UserDAO userDAO;
    private TransactionDAO transactionDAO;

    public WalletService() {
        userDAO = new UserDAO();
        transactionDAO = new TransactionDAO();
    }

    public double checkBalance(String phone) {
        User user = userDAO.getUserByPhone(phone);
        if (user != null) {
            return user.getBalance();
        }
        return 0.0;
    }

    public boolean addMoney(String phone, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }

        User user = userDAO.getUserByPhone(phone);
        if (user == null) return false;

        double newBalance = user.getBalance() + amount;
        boolean updated = userDAO.updateBalance(phone, newBalance);

        if (updated) {
            Transaction transaction = new Transaction(
                    phone,
                    phone,
                    "ADD_MONEY",
                    amount,
                    LocalDateTime.now().toString()
            );
            transactionDAO.addTransaction(transaction);
        }

        return updated;
    }

    public boolean sendMoney(String senderPhone, String receiverPhone, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }

        if (senderPhone.equals(receiverPhone)) {
            System.out.println("You cannot send money to your own account.");
            return false;
        }

        User sender = userDAO.getUserByPhone(senderPhone);
        User receiver = userDAO.getUserByPhone(receiverPhone);

        if (sender == null || receiver == null) {
            System.out.println("Sender or receiver not found!");
            return false;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient balance!");
            return false;
        }

        double senderNewBalance = sender.getBalance() - amount;
        double receiverNewBalance = receiver.getBalance() + amount;

        boolean senderUpdated = userDAO.updateBalance(senderPhone, senderNewBalance);
        boolean receiverUpdated = userDAO.updateBalance(receiverPhone, receiverNewBalance);

        if (senderUpdated && receiverUpdated) {
            Transaction transaction = new Transaction(
                    senderPhone,
                    receiverPhone,
                    "SEND_MONEY",
                    amount,
                    LocalDateTime.now().toString()
            );
            transactionDAO.addTransaction(transaction);
            return true;
        }

        return false;
    }

    public boolean cashOut(String phone, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }

        User user = userDAO.getUserByPhone(phone);
        if (user == null) return false;

        if (user.getBalance() < amount) {
            System.out.println("Insufficient balance!");
            return false;
        }

        double newBalance = user.getBalance() - amount;
        boolean updated = userDAO.updateBalance(phone, newBalance);

        if (updated) {
            Transaction transaction = new Transaction(
                    phone,
                    "CASH_OUT",
                    "CASH_OUT",
                    amount,
                    LocalDateTime.now().toString()
            );
            transactionDAO.addTransaction(transaction);
        }

        return updated;
    }

    public List<Transaction> getTransactionHistory(String phone) {
        return transactionDAO.getTransactionsByPhone(phone);
    }
}
