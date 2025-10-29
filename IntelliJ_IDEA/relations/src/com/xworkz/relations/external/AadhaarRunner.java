package com.xworkz.relations.external;
import com.xworkz.relations.internal.Person;
import com.xworkz.relations.internal.Aadhaar;

 public class AadhaarRunner {

    public static void main(String[] args) {
        Aadhaar aadhaar = new Aadhaar(456789123654L, "Bangalore");
        Person persons = new Person("Ajay", 23, aadhaar);
        persons.displayPersonInfo();
        aadhaar. displayAadhaarInfo();
    }

}