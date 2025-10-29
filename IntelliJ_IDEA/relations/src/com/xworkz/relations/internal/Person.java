package com.xworkz.relations.internal;

public class Person {

    public String name;
    public int age;
    public Aadhaar aadhaar; // one-to-one association

    public Person(String name, int age, Aadhaar aadhaar) {
        this.name = name;
        this.age = age;
        this.aadhaar = aadhaar;
    }


        public void displayPersonInfo() {
            System.out.println("Person Name: " + name);
            System.out.println("Age: " + age);
            aadhaar.displayAadhaarInfo();
        }
    }

