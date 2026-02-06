package org.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    // Статичний екземпляр класу (Singleton)
    private static Database instance;

    // Збережене з'єднання з БД
    private Connection connection;

    // Параметри підключення до H2
//    private static final String URL = "jdbc:h2:~/HW-Modul6";
    private static final String URL = "jdbc:h2:file:./HW-Modul6";

    // база у корені проекту
    private static final String USER = "";
    private static final String PASSWORD = "";

    // Приватний конструктор для запобігання створенню через new
    private Database() {
        try {
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to the database", e);
        }
    }

    // Метод для отримання єдиного екземпляру класу
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    // Метод для отримання Connection
    public Connection getConnection() {
        return connection;
    }
}
