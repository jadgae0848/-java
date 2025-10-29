package com.xworkz.relations.internal;

public class Library {
    private String name;
    private Book[] books;

    public Library(String name, Book[] books) {
        this.name = name;
        this.books = books;
    }

    public void displayLibrary() {
        System.out.println("Library Name: " + name);
        System.out.println("Books in the Library:");
        for (Book b : books) {
            b.displayBook();
            System.out.println("-------------------");
        }
    }
}

