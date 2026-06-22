import java.util.List;

public class LibraryAutoSaveThread extends Thread {
    private List<Book> books;

    public LibraryAutoSaveThread(List<Book> books) {
        this.books = books;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(1800000);
                LibraryFileHandler.saveToFile(books);
                System.out.println("(Auto-saved library data)");
            }
        } catch (InterruptedException e) {
            System.out.println("Auto-save stopped.");
        }
    }
}
