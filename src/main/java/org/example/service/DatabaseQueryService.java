package org.example.service;

import org.example.db.Database;
import org.example.model.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static java.lang.System.*;

public class DatabaseQueryService {

    // З'єднання з БД
    private final Connection connection = Database.getInstance().getConnection();

    // ===== find_max_projects_client =====
    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> result = new ArrayList<>();
        String sql = readSqlFile("find_max_projects_client.sql");

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new MaxProjectCountClient(
                        rs.getString("name"),
                        rs.getInt("project_count")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findMaxProjectsClient", e);
        }

        return result;
    }

    // ===== find_longest_project =====
    public List<LongestProject> findLongestProject() {
        List<LongestProject> result = new ArrayList<>();
        String sql = readSqlFile("find_longest_project.sql");

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new LongestProject(
                        rs.getInt("id"),
                        rs.getInt("duration_months")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findLongestProject", e);
        }

        return result;
    }

    // ===== find_max_salary_worker =====
    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        List<MaxSalaryWorker> result = new ArrayList<>();
        String sql = readSqlFile("find_max_salary_worker.sql");

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new MaxSalaryWorker(
                        rs.getString("name"),
                        rs.getInt("salary")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findMaxSalaryWorker", e);
        }

        return result;
    }

    // ===== find_youngest_eldest_workers =====
    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        List<YoungestEldestWorker> result = new ArrayList<>();
        String sql = readSqlFile("find_youngest_eldest_workers.sql");

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new YoungestEldestWorker(
                        rs.getString("type"),
                        rs.getString("name"),
                        rs.getString("birthday")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findYoungestEldestWorkers", e);
        }

        return result;
    }

    // ===== find_project_prices =====
    public List<ProjectPrice> findProjectPrices() {
        List<ProjectPrice> result = new ArrayList<>();
        String sql = readSqlFile("print_project_prices.sql");

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new ProjectPrice(
                        rs.getInt("project_id"),
                        rs.getLong("price")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findProjectPrices", e);
        }

        return result;
    }

    // ===== Зчитування SQL-файлів =====
    private String readSqlFile(String fileName) {
        try {
            return Files.readString(Path.of("sql/" + fileName));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read SQL file: " + fileName, e);
        }
    }

    // ===== main для перевірки =====
    public static void main(String[] args) {
        DatabaseQueryService service = new DatabaseQueryService();

        service.findMaxProjectsClient().forEach(out::println);
        service.findLongestProject().forEach(out::println);
        service.findMaxSalaryWorker().forEach(out::println);
        service.findYoungestEldestWorkers().forEach(out::println);
        service.findProjectPrices().forEach(out::println);
    }
}
