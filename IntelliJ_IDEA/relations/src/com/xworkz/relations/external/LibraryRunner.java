package com.xworkz.relations.external;
import com.xworkz.relations.internal.Book;
import com.xworkz.relations.internal.Library;
public class LibraryRunner {
    public static void main(String[] args) {
        Book book1 = new Book("Wings of Fire", "A.P.J Abdul Kalam");
        Book book2 = new Book("Java Programming", "James Gosling");
        Book book3 = new Book("Think Like a Monk", "Jay Shetty");

        Book[] books = {book1, book2, book3};

        Library library = new Library("City Central Library", books);
        library.displayLibrary();
    }
}
