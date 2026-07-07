package service;

import dao.TransactionDAO;
import dao.UserDAO;
import model.Transaction;
import model.User;

import java.util.List;

public class AdminService {
    private UserDAO userDAO;
    private TransactionDAO transactionDAO;

    public AdminService() {
        userDAO = new UserDAO();
        transactionDAO = new TransactionDAO();
    }

    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public List<Transaction> getAllTransactions() {
        return transactionDAO.getAllTransactions();
    }

    public User searchUser(String phone) {
        return userDAO.getUserByPhone(phone);
    }
}
