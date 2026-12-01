import java.util.ArrayList;
import java.util.List;

/**
 * TDLIBRARY - Q2 : the library keeps its funds (books and discs) and
 * the items currently borrowed by its members.
 */
public class Library {

    private List<LibraryBook> books = new ArrayList<>();
    private List<Disc> discs = new ArrayList<>();
    private List<LibraryBook> booksBorrowed = new ArrayList<>();
    private List<Disc> discsBorrowed = new ArrayList<>();

    // ================= Funds of the library =================

    public void addBook(LibraryBook b) {
        books.add(b);
    }

    public void addDisc(Disc d) {
        discs.add(d);
    }

    public void printBooks() {
        System.out.println("--- Books of the library ---");
        if (books.isEmpty()) {
            System.out.println("(none)");
        }
        for (LibraryBook b : books) {
            System.out.println(b);
        }
    }

    public void printDiscs() {
        System.out.println("--- Discs of the library ---");
        if (discs.isEmpty()) {
            System.out.println("(none)");
        }
        for (Disc d : discs) {
            System.out.println(d);
        }
    }

    // ================= Borrowing (add) and returning (delete) =================

    /** A member borrows a book: it must belong to the library and not be borrowed already. */
    public boolean addBookBorrowed(LibraryBook b) {
        if (!books.contains(b)) {
            System.out.println("Cannot borrow: this book does not belong to the library.");
            return false;
        }
        if (booksBorrowed.contains(b)) {
            System.out.println("Cannot borrow: book " + b.getCode() + " is already borrowed.");
            return false;
        }
        booksBorrowed.add(b);
        return true;
    }

    /** A member returns a book. */
    public boolean deleteBookBorrowed(LibraryBook b) {
        boolean removed = booksBorrowed.remove(b);
        if (!removed) {
            System.out.println("Cannot return: book " + b.getCode() + " was not borrowed.");
        }
        return removed;
    }

    /** A member borrows a disc: it must belong to the library and not be borrowed already. */
    public boolean addDiscBorrowed(Disc d) {
        if (!discs.contains(d)) {
            System.out.println("Cannot borrow: this disc does not belong to the library.");
            return false;
        }
        if (discsBorrowed.contains(d)) {
            System.out.println("Cannot borrow: disc " + d.getCode() + " is already borrowed.");
            return false;
        }
        discsBorrowed.add(d);
        return true;
    }

    /** A member returns a disc. */
    public boolean deleteDiscBorrowed(Disc d) {
        boolean removed = discsBorrowed.remove(d);
        if (!removed) {
            System.out.println("Cannot return: disc " + d.getCode() + " was not borrowed.");
        }
        return removed;
    }

    public void printItemsBorrowed() {
        System.out.println("--- Items currently borrowed ---");
        if (booksBorrowed.isEmpty() && discsBorrowed.isEmpty()) {
            System.out.println("(none)");
        }
        for (LibraryBook b : booksBorrowed) {
            System.out.println(b);
        }
        for (Disc d : discsBorrowed) {
            System.out.println(d);
        }
    }
}
