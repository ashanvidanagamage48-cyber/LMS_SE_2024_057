package lms.service;

import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Member;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Library {
    private final List<LibraryItem> items = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public void printAllLateFees(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        }
        System.out.println("--- Late fees if " + daysLate + " day(s) late ---");
        for (LibraryItem item : items) {
            System.out.println(item.getTitle() + ": " + item.calculateLateFee(daysLate));
        }
    }

    public void addItem(LibraryItem item) {
        LibraryItem validItem = Objects.requireNonNull(item, "Item cannot be null");
        items.add(validItem);
        System.out.println("Added via addItem(LibraryItem): " + validItem.getTitle());
    }

    public void addItem(Book book) {
        Book validBook = Objects.requireNonNull(book, "Book cannot be null");
        items.add(validBook);
        System.out.println("Added via addItem(Book) - extra step: logging to 'new arrivals': " + validBook.getTitle());
    }

    public void addItem(DVD dvd) {
        DVD validDvd = Objects.requireNonNull(dvd, "DVD cannot be null");
        items.add(validDvd);
        System.out.println("Added via addItem(DVD) - extra step: checking disc condition: " + validDvd.getTitle());
    }

    public void addMember(Member member) {
        Member validMember = Objects.requireNonNull(member, "Member cannot be null");
        members.add(validMember);
    }

    public void streamIfPossible(LibraryItem item) {
        LibraryItem validItem = Objects.requireNonNull(item, "Item cannot be null");
        if (validItem instanceof DVD dvd) {
            System.out.println("Streaming \"" + dvd.getTitle() + "\" (" + dvd.getDurationMinutes() + " min)...");
        } else {
            System.out.println(validItem.getTitle() + " cannot be streamed - it isn't a DVD.");
        }
    }

    public void listItems() {
        System.out.println("--- Items in the library ---");
        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }

    public void listMembers() {
        System.out.println("--- Registered members ---");
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public List<LibraryItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }
}
