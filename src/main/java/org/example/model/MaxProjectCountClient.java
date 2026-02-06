package org.example.model;

public class MaxProjectCountClient {

    // Ім'я клієнта
    private String name;

    // Кількість проєктів
    private int projectCount;

    public MaxProjectCountClient(String name, int projectCount) {
        this.name = name;
        this.projectCount = projectCount;
    }

    public String getName() {
        return name;
    }

    public int getProjectCount() {
        return projectCount;
    }

    @Override
    public String toString() {
        return name + " -> " + projectCount;
    }
}
