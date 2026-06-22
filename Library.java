import java.util.*;

public class Library implements Borrowable {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void viewBooks() {
        System.out.println("\n--- Library Books ---");
        for (Book b : books) System.out.println(b.getDetails());
    }

    @Override
    public void borrowBook(String title) throws BookUnavailableException {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (b.isAvailable()) {
                    b.borrow();
                    System.out.println("You borrowed: " + title);
                    return;
                } else {
                    throw new BookUnavailableException("Book already borrowed!");
                }
            }
        }
        throw new BookUnavailableException("Book not found!");
    }

    @Override
    public void returnBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.returnBook();
                System.out.println("Book returned: " + title);
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public List<Book> getBooks() {
        return books;
    }
}

