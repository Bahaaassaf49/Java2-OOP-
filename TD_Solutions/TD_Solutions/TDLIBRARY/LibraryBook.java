import java.util.List;

/**
 * TDLIBRARY - Q1 : a book stores the name of each author, the title, the publisher name,
 * the year of publication, the number of pages and a unique code.
 */
public class LibraryBook extends Item {

    private int nbPages;

    public LibraryBook(List<String> authors, String title, String publisher, int year, int nbPages) {
        super(authors, title, publisher, year);
        this.nbPages = nbPages;
    }

    public int getNbPages() {
        return nbPages;
    }

    @Override
    public String toString() {
        return "Book [" + super.toString() + ", pages = " + nbPages + "]";
    }
}
