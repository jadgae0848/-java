package com.xworkz.relations.internal;

public class University {
    private String uniName;
    private Department[] departments;

    public University(String uniName, Department[] departments) {
        this.uniName = uniName;
        this.departments = departments;
    }

    public void displayUniversity() {
        System.out.println("University Name: " + uniName);
        System.out.println("Departments under this University:");
        for (Department d : departments) {
            d.displayDepartment();
        }
    }
}

