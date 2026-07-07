
    package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class DBConnection {
        private static DBConnection instance;
        private Connection connection;

        private final String URL = "jdbc:mysql://localhost:3306/digital_wallet";
        private final String USER = "root";
        private final String PASSWORD = ""; // put your MySQL password here if needed

        private DBConnection() {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connected successfully!");
            } catch (SQLException e) {
                System.out.println("Database connection failed!");
                e.printStackTrace();
            }
        }

        public static DBConnection getInstance() {
            if (instance == null) {
                instance = new DBConnection();
            }
            return instance;
        }

        public Connection getConnection() {
            return connection;
        }
    }

