package com.xworkz.relations.internal;

public class Employee {
    private String name;
    private int empId;
    private Departmentss department;

    public Employee(String name, int empId, Departmentss department) {
        this.name = name;
        this.empId = empId;
        this.department = department;
    }

    public void displayEmployee() {
        System.out.println("Employee: " + name + " (ID: " + empId + ")");
        department.displayDepartmentss();
    }
}
