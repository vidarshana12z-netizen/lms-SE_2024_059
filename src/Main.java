package PACKAGE_NAME;

import PACKAGE_NAME.lms.model.*;
import PACKAGE_NAME.lms.services.Library;


public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("B001", "Clean Code", "Robert C. Martin");
        Book b2 = new Book("B002", "Effective Java", "Joshua Bloch");
        DVD d1 = new DVD("D001", "Introduction to Algorithms", 120);

        // Static binding: the compiler picks the overload matching each
        // variable's DECLARED type (Book, Book, DVD) at compile time.
        library.addItem(b1);
        library.addItem(b2);
        library.addItem(d1);

        library.addMember(new Student("M001", "Nadeesha Perera"));
        library.addMember(new Staff("M002", "Mr. Kasun Silva"));

        library.listItem();
        library.listMembers();

        // Dynamic binding: same loop, different calculateLateFee() per object.
        library.printLateFeeAll(3);

        // instanceof: only DVDs can be streamed.
        library.streamIfPossible(d1);
        library.streamIfPossible(b1);
    }
}