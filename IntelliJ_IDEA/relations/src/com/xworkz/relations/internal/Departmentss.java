package com.xworkz.relations.internal;

public class Departmentss {
    public String deptName;
    public Company company;

    public Departmentss(String deptName, Company company) {
        this.deptName = deptName;
        this.company = company;
    }

    public void displayDepartmentss() {
        System.out.println("Department: " + deptName);
        company.displayCompany();
    }
}
