package com.example.LIBRARY.model;

public class Member {

    private int id;
    private String name;

    // Default constructor
    public Member() {
    }

    // Parameterized constructor
    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
