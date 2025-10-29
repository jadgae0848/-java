package com.xworkz.relations.internal;

public class Aadhaar {
        public long aadhaarNumber;
        public String address;

        public Aadhaar(long aadhaarNumber, String address) {
            this.aadhaarNumber = aadhaarNumber;
            this.address = address;
        }

        public void displayAadhaarInfo() {
            System.out.println("Aadhaar Number: " + aadhaarNumber);
            System.out.println("Address: " + address);
        }
    }

