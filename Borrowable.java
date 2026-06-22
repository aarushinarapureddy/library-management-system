public interface Borrowable {
    void borrowBook(String title) throws BookUnavailableException;
    void returnBook(String title);
}
