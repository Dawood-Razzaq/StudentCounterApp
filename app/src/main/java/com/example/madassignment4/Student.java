package com.example.madassignment4;

public class Student {
    private String id;
    private String name;
    private String section;
    private long number;

    public Student() {
        // Public no-arg constructor required for Firestore deserialization
    }

    public Student(String id, String name, String section, long number) {
        this.id = id;
        this.name = name;
        this.section = section;
        this.number = number;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }
}
