// ===================== Exercise 5 : Library borrowings =====================

// 1. class EmpruntNB
class EmpruntNB {
    private String bookTitle;
    private int numberOfBorrows;

    public EmpruntNB(String bookTitle, int numberOfBorrows) {
        this.bookTitle = bookTitle;
        this.numberOfBorrows = numberOfBorrows;
    }

    // accessors
    public String getBookTitle()     { return bookTitle; }
    public int getNumberOfBorrows()  { return numberOfBorrows; }

    // mutators
    public void setBookTitle(String bookTitle)           { this.bookTitle = bookTitle; }
    public void setNumberOfBorrows(int numberOfBorrows)  { this.numberOfBorrows = numberOfBorrows; }

    public String toString() {
        return bookTitle + " (" + numberOfBorrows + " borrows)";
    }
}
