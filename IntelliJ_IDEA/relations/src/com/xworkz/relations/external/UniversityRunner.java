package com.xworkz.relations.external;

import com.xworkz.relations.internal.Student;
import com.xworkz.relations.internal.Professor;
import com.xworkz.relations.internal.Department;
import com.xworkz.relations.internal.University;

public class UniversityRunner {
    public static void main(String[] args) {

        Student student1 = new Student("Anita", 101);
        Student student2 = new Student("Bharath", 102);
        Student student3 = new Student("Chitra", 103);
        Student student4 = new Student("Dinesh", 104);

        Professor professor1 = new Professor("Dr. Ramesh", "Mathematics", new Student[]{student1, student2});
        Professor professor2 = new Professor("Dr. Kavitha", "Physics", new Student[]{student2, student3});
        Professor professor3 = new Professor("Dr. Suresh", "Chemistry", new Student[]{student1, student3, student4});

        Department department1 = new Department("Science", new Professor[]{professor1, professor2});
        Department department2 = new Department("Engineering", new Professor[]{professor3});

        University university = new University("National Technological University", new Department[]{department1, department2});

        university.displayUniversity();
    }
}

