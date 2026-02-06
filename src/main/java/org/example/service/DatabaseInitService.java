package org.example.service;

import org.example.db.Database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitService {

    // Головний метод для ініціалізації структури БД
    public static void main(String[] args) {
        // Отримуємо з'єднання з БД через Singleton
        Connection connection = Database.getInstance().getConnection();

        try {
            // Зчитуємо SQL файл
            String sql = Files.readString(Path.of("sql/init_db.sql"));

            // Виконуємо SQL запити з файлу
            try (Statement statement = connection.createStatement()) {
                statement.execute(sql);
            }

            // Повідомлення про успішну ініціалізацію
            System.out.println("Database has been initialized successfully");

        } catch (IOException e) {
            throw new RuntimeException("Failed to read init_db.sql file", e);
        } catch (Exception e) {
            throw new RuntimeException("An error occurred during database initialization", e);
        }
    }
}
