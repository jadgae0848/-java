package com.xworkz.relations.external;

import com.xworkz.relations.internal.Group;
import com.xworkz.relations.internal.Company;
import com.xworkz.relations.internal.Departmentss;
import com.xworkz.relations.internal.Employee;

public class CompanyRunner {
    public static void main(String[] args) {

        Group group = new Group("Tata Group");
        Company company = new Company("Tata Motors", group);

        Departmentss production = new Departmentss("Production", company);
        Departmentss design = new Departmentss("Design", company);

        Employee employee1 = new Employee("Arun", 101, production);
        Employee employee2 = new Employee("Bina", 102, design);
        Employee employee3 = new Employee("Chitra", 103, design);

        employee1.displayEmployee();
        employee2.displayEmployee();
        employee3.displayEmployee();
    }
}

