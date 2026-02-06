package org.example.model;

public class ProjectPrice {

    // Ідентифікатор проєкту
    private int projectId;

    // Вартість проєкту
    private long price;

    public ProjectPrice(int projectId, long price) {
        this.projectId = projectId;
        this.price = price;
    }

    public int getProjectId() {
        return projectId;
    }

    public long getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Project " + projectId + " -> " + price;
    }
}
