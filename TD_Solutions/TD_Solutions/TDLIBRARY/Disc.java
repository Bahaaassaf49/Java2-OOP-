import java.util.ArrayList;
import java.util.List;

/**
 * TDLIBRARY - Q1 : a disc stores the name of each author (singer, group, composer...),
 * the album title, the title of each piece, the publisher, the year and a unique code.
 */
public class Disc extends Item {

    private List<String> pieces;    // title of each piece of the disc

    /** The "title" of the item is the album title. */
    public Disc(List<String> authors, String albumTitle, List<String> pieces,
                String publisher, int year) {
        super(authors, albumTitle, publisher, year);
        this.pieces = new ArrayList<>(pieces);
    }

    public List<String> getPieces() {
        return pieces;
    }

    @Override
    public String toString() {
        return "Disc [" + super.toString() + ", pieces = " + pieces + "]";
    }
}
