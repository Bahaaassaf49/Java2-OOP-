import java.util.ArrayList;

/**
 * Exercise - 2. class Author
 * An author has a name and a list (ArrayList) of the books he/she wrote.
 */
public class Author {

    private String name;
    private ArrayList<Book> books;

    public Author(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /** Adds the book if it does not exist in the list, otherwise throws an exception. */
    public void addBook(Book b) {
        if (books.contains(b)) {
            throw new IllegalArgumentException("The book \"" + b.getTitle()
                    + "\" already exists in the list of " + name + ".");
        }
        books.add(b);
    }

    /** Deletes from the list all the books having a quantity equal to 0. */
    public void delBooks() {
        books.removeIf(b -> b.getQuantity() == 0);
    }

    /** Author name, number of books written, and the information on each book. */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Author: ").append(name)
          .append(" | number of books: ").append(books.size()).append("\n");
        for (Book b : books) {
            sb.append("   ").append(b).append("\n");
        }
        return sb.toString();
    }
}
