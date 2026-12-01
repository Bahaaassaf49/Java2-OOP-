/**
 * Exercise - 3. Application Test
 */
public class Test {
    public static void main(String[] args) {
        try {
            // Creates an array of 4 books and instantiates its elements
            Book[] books = new Book[4];
            books[0] = new Book("Java for Beginners", 25);
            books[1] = new Book("Data Structures", 40);
            books[2] = new Book("Databases", 30);
            books[3] = new Book("Web Development", -5.0); // invalid price -> default 10

            // Creates an array of 2 authors and instantiates its elements
            Author[] authors = new Author[2];
            authors[0] = new Author("Samiraa33");
            authors[1] = new Author("Raso");

            books[0].increase(5);        // increases the book of index 0 with 5 copies
            books[2].increase(10);       // increases the book of index 2 with 10 copies
            books[0].decrease();         // decreases the book of index 0
            books[2].decrease();         // decreases the book of index 2

            authors[0].addBook(books[0]);   // books of index 0 and 1 -> author 0
            authors[0].addBook(books[1]);
            authors[1].addBook(books[2]);   // books of index 2 and 3 -> author 1
            authors[1].addBook(books[3]);

            // Displays information of both authors
            System.out.print(authors[0]);
            System.out.println();
            System.out.print(authors[1]);

        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
