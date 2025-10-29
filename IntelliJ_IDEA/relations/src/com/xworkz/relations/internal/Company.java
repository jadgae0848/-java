package com.xworkz.relations.internal;

public class Company {
    public String companyName;
    public Group group;

    public Company(String companyName, Group group) {
        this.companyName = companyName;
        this.group = group;
    }

    public void displayCompany() {
        System.out.println("Company: " + companyName);
        group.displayGroup();
    }
}
