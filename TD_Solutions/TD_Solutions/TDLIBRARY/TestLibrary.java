import java.util.Arrays;

/**
 * TDLIBRARY - Test of the classes Item, Book, Disc and Library.
 */
public class TestLibrary {
    public static void main(String[] args) {

        Library lib = new Library();

        LibraryBook b1 = new LibraryBook(Arrays.asList("Joshua Bloch"), "Effective Java", "Addison-Wesley", 2018, 412);
        LibraryBook b2 = new LibraryBook(Arrays.asList("Cay Horstmann", "Gary Cornell"), "Core Java", "Pearson", 2021, 1056);
        Disc d1 = new Disc(Arrays.asList("Fairuz"), "Kifak Inta",
                Arrays.asList("Kifak Inta", "Habaytak Bisayf", "Li Beirut"), "Voix de l'Orient", 1991);
        Disc d2 = new Disc(Arrays.asList("Queen"), "A Night at the Opera",
                Arrays.asList("Death on Two Legs", "Bohemian Rhapsody", "Love of My Life"), "EMI", 1975);

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addDisc(d1);
        lib.addDisc(d2);

        lib.printBooks();
        lib.printDiscs();

        System.out.println("\n>> Borrowing b1, b2 and d2");
        lib.addBookBorrowed(b1);
        lib.addBookBorrowed(b2);
        lib.addDiscBorrowed(d2);
        lib.printItemsBorrowed();

        System.out.println("\n>> Trying to borrow b1 again");
        lib.addBookBorrowed(b1);

        System.out.println("\n>> Returning b1 and d2");
        lib.deleteBookBorrowed(b1);
        lib.deleteDiscBorrowed(d2);
        lib.printItemsBorrowed();

        System.out.println("\n>> Returning d1 (never borrowed)");
        lib.deleteDiscBorrowed(d1);
    }
}
