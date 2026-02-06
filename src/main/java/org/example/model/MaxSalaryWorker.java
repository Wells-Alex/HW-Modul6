package org.example.model;

public class MaxSalaryWorker {

    // Ім'я працівника
    private String name;

    // Заробітна плата
    private int salary;

    public MaxSalaryWorker(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " -> " + salary;
    }
}
