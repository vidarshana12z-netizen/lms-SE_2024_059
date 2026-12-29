package src;

import src.lms.model.*;
import src.lms.services.Library;


public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book = new Book("B001", "Clean Code", "Robert C. Martin");
        DVD dvd = new DVD("D001", "Introduction to Algorithms", 120);
        Magazine mag = new Magazine("G001", "Software Weekly", 42);

        library.addItem(book);
        library.addItem(dvd);
        library.addItem(mag);

        Student nadeesha = new Student("M001", "Nadeesha Perera");
        Staff kasun = new Staff("M002", "Mr. Kasun Silva");
        library.addMember(nadeesha);
        library.addMember(kasun);

        // Abstract method: three classes, three different fee rules
        library.printLateFeeAll(3);

        // Loanable interface
        System.out.println("--- Loans ---");
        library.lend(book, nadeesha);
        library.lend(book, kasun);      // already on loan
        library.lend(dvd, kasun);
        library.lend(mag, kasun);

        // Reservable interface: only Book qualifies
        System.out.println("--- Reservations ---");
        library.reserveIfPossible(book, kasun);
        library.reserveIfPossible(dvd, nadeesha);

        // Comparable
        library.printMembersByActivity();
    }
}