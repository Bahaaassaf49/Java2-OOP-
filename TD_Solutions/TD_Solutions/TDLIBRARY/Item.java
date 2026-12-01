import java.util.ArrayList;
import java.util.List;

/**
 * TDLIBRARY - Q1 : an Item is any copy of a book or a disc of the library.
 * The unique code corresponds to the order of creation of the item.
 */
public abstract class Item {

    /** Number of items created so far. */
    private static int counter = 0;

    private final int code;
    private List<String> authors;
    private String title;
    private String publisher;
    private int year;

    public Item(List<String> authors, String title, String publisher, int year) {
        counter++;
        this.code = counter;                       // order of creation
        this.authors = new ArrayList<>(authors);
        this.title = title;
        this.publisher = publisher;
        this.year = year;
    }

    public int getCode() {
        return code;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "code = " + code
                + ", authors = " + String.join(", ", authors)
                + ", title = \"" + title + "\""
                + ", publisher = " + publisher
                + ", year = " + year;
    }
}
