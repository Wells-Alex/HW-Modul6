package org.example.model;

public class LongestProject {

    // Ідентифікатор проєкту
    private int projectId;

    // Тривалість проєкту в місяцях
    private int durationMonths;

    public LongestProject(int projectId, int durationMonths) {
        this.projectId = projectId;
        this.durationMonths = durationMonths;
    }

    public int getProjectId() {
        return projectId;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    @Override
    public String toString() {
        return "Project " + projectId + " -> " + durationMonths + " months";
    }
}
