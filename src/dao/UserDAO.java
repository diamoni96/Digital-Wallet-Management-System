

    package dao;

import database.DBConnection;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

    public class UserDAO {
        private Connection connection;

        public UserDAO() {
            connection = DBConnection.getInstance().getConnection();
        }

        public boolean registerUser(User user) {
            String query = "INSERT INTO users (name, phone, pin, balance) VALUES (?, ?, ?, ?)";

            try {
                PreparedStatement pst = connection.prepareStatement(query);
                pst.setString(1, user.getName());
                pst.setString(2, user.getPhone());
                pst.setString(3, user.getPin());
                pst.setDouble(4, user.getBalance());

                return pst.executeUpdate() > 0;
            } catch (SQLException e) {
                System.out.println("Registration failed!");
                return false;
            }
        }

        public User login(String phone, String pin) {
            String query = "SELECT * FROM users WHERE phone = ? AND pin = ?";

            try {
                PreparedStatement pst = connection.prepareStatement(query);
                pst.setString(1, phone);
                pst.setString(2, pin);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("phone"),
                            rs.getString("pin"),
                            rs.getDouble("balance")
                    );
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        public User getUserByPhone(String phone) {
            String query = "SELECT * FROM users WHERE phone = ?";

            try {
                PreparedStatement pst = connection.prepareStatement(query);
                pst.setString(1, phone);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("phone"),
                            rs.getString("pin"),
                            rs.getDouble("balance")
                    );
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        public boolean updateBalance(String phone, double newBalance) {
            String query = "UPDATE users SET balance = ? WHERE phone = ?";

            try {
                PreparedStatement pst = connection.prepareStatement(query);
                pst.setDouble(1, newBalance);
                pst.setString(2, phone);

                return pst.executeUpdate() > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        public List<User> getAllUsers() {
            List<User> users = new ArrayList<>();
            String query = "SELECT * FROM users";

            try {
                Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(query);

                while (rs.next()) {
                    users.add(new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("phone"),
                            rs.getString("pin"),
                            rs.getDouble("balance")
                    ));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            return users;
        }
    }

