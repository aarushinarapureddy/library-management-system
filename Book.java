public class Book {
    protected String title;
    protected String author;
    protected boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return !isBorrowed;
    }

    public void borrow() {
        this.isBorrowed = true;
    }

    public void returnBook() {
        this.isBorrowed = false;
    }

    public String getDetails() {
        return title + " by " + author + (isBorrowed ? " [Borrowed]" : " [Available]");
    }
}

