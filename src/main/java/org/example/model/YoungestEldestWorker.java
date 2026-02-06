package org.example.model;

public class YoungestEldestWorker {

    // Тип (YOUNGEST / ELDEST)
    private String type;

    // Ім'я працівника
    private String name;

    // Дата народження
    private String birthday;

    public YoungestEldestWorker(String type, String name, String birthday) {
        this.type = type;
        this.name = name;
        this.birthday = birthday;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getBirthday() {
        return birthday;
    }

    @Override
    public String toString() {
        return type + ": " + name + " (" + birthday + ")";
    }
}
