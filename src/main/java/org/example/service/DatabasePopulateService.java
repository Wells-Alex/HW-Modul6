package org.example.service;

import org.example.db.Database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Statement;

public class DatabasePopulateService {

    // Головний метод для наповнення таблиць БД даними
    public static void main(String[] args) {
        // Отримуємо з'єднання з БД через Singleton
        Connection connection = Database.getInstance().getConnection();

        try {
            // Зчитуємо SQL файл з INSERT-запитами
            String sql = Files.readString(Path.of("sql/populate_db.sql"));

            // Виконуємо SQL запити з файлу
            try (Statement statement = connection.createStatement()) {
                statement.execute(sql);
            }

            // Повідомлення про успішне наповнення БД
            System.out.println("Database tables have been populated successfully");

        } catch (IOException e) {
            throw new RuntimeException("Failed to read populate_db.sql file", e);
        } catch (Exception e) {
            throw new RuntimeException("An error occurred during database population", e);
        }
    }
}
