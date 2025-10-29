package com.xworkz.relations.internal;

public class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void displayStudent() {
        System.out.println("Student Name: " + name );
        System.out.println("Student id: " + id );
    }
}
