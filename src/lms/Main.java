package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Staff;
import lms.model.Student;
import lms.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("B001", "Clean Code", "Robert C. Martin");
        Book book2 = new Book("B002", "Effective Java", "Joshua Bloch");
        DVD dvd1 = new DVD("D001", "Introduction to Algorithms", 120);
        Magazine magazine1 = new Magazine("MG01", "IEEE Spectrum", 412);

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(dvd1);
        library.addItem(magazine1);

        library.addMember(new Student("M001", "Nadeesha Perera"));
        library.addMember(new Staff("M002", "Mr. Kasun Silva"));

        library.listItems();
        library.listMembers();

        library.printAllLateFees(3);

        library.streamIfPossible(dvd1);
        library.streamIfPossible(book1);
        library.streamIfPossible(magazine1);
    }
}