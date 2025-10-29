package com.xworkz.relations.internal;

public class Department {
    public String deptName;
    public Professor[] professors;

    public Department(String deptName, Professor[] professors) {
        this.deptName = deptName;
        this.professors = professors;
    }

    public void displayDepartment() {
        System.out.println("Department: " + deptName);
        for (Professor p : professors) {
            p.displayProfessor();
        }
    }
}
