public class Book {
    private int index;
    private String author;
    private String bookName;
    private String bookPages;
    private String genre;
    private int quantity;  // NEW: to support orders

    // Constructor
    public Book(int index, String author, String bookName, String genre, String bookPages, int quantity) {
        this.index = index;
        this.author = author;
        this.bookName = bookName;
        this.bookPages = bookPages;
        this.genre = genre;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBookPages() {
        return bookPages;
    }

    public void setBookPages(String bookPages) {
        this.bookPages = bookPages;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // toString method to print book details
    @Override
    public String toString() {
        return "Book{" +
                "index=" + index +
                ", author='" + author + '\'' +
                ", bookName='" + bookName + '\'' +
                ", bookPages='" + bookPages + '\'' +
                ", genre='" + genre + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
