package com.xworkz.relations.internal;


public class Professor {
    private String name;
    private String subject;
    private Student[] students;

    public Professor(String name, String subject, Student[] students) {
        this.name = name;
        this.subject = subject;
        this.students = students;
    }

    public void displayProfessor() {
        System.out.println("Professor Name: " + name);
        System.out.println("Subject: " + subject);
        System.out.println("Students taught by this professor:");
        for (Student student : students) {
            student.displayStudent();
        }
    }
}
