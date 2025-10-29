package com.xworkz.inheritance.extranal;


import com.xworkz.inheritance.internal.Apple;
import com.xworkz.inheritance.internal.Fruits;
import com.xworkz.inheritance.internal.Mango;

public class FruitsRunner {

    public static void main(String[] args) {

        Fruits fruit = new Fruits();

        Apple apple = new Apple("Apple");
        apple.appleDetails();

        Mango mango = new Mango("Mange");
        mango.mangoDetails();

    }
}