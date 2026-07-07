package dao;

import database.DBConnection;
import model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    private Connection connection;

    public TransactionDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    public boolean addTransaction(Transaction transaction) {
        String query = "INSERT INTO transactions (sender_phone, receiver_phone, type, amount, date_time) VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement pst = connection.prepareStatement(query);
            pst.setString(1, transaction.getSenderPhone());
            pst.setString(2, transaction.getReceiverPhone());
            pst.setString(3, transaction.getType());
            pst.setDouble(4, transaction.getAmount());
            pst.setString(5, transaction.getDateTime());

            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Transaction> getTransactionsByPhone(String phone) {
        List<Transaction> transactions = new ArrayList<>();
        String query = "SELECT * FROM transactions WHERE sender_phone = ? OR receiver_phone = ? ORDER BY transaction_id DESC";

        try {
            PreparedStatement pst = connection.prepareStatement(query);
            pst.setString(1, phone);
            pst.setString(2, phone);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getString("sender_phone"),
                        rs.getString("receiver_phone"),
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("date_time")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }

    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String query = "SELECT * FROM transactions ORDER BY transaction_id DESC";

        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getString("sender_phone"),
                        rs.getString("receiver_phone"),
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("date_time")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }
}
