import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryAutoSaveThread autoSave = new LibraryAutoSaveThread(library.getBooks());
        autoSave.start();

        Scanner sc = new Scanner(System.in);

        // Preloaded books
            library.addBook(new PrintedBook("The Alchemist", "Paulo Coelho", 208));
            library.addBook(new EBook("Clean Code", "Robert Martin", 1.5));
            library.addBook(new PrintedBook("1984", "George Orwell", 328));
            library.addBook(new PrintedBook("To Kill a Mockingbird", "Harper Lee", 281));
            library.addBook(new PrintedBook("The Great Gatsby", "F. Scott Fitzgerald", 180));
            library.addBook(new PrintedBook("Pride and Prejudice", "Jane Austen", 279));
            library.addBook(new PrintedBook("The Catcher in the Rye", "J.D. Salinger", 214));
            library.addBook(new PrintedBook("The Hobbit", "J.R.R. Tolkien", 310));
            


        System.out.print("Enter your name: ");
        Member member = new Member(sc.nextLine());

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Saved File");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear input buffer

            try {
                switch (choice) {
                    case 1:
                        library.viewBooks();
                        break;

                    case 2:
                        System.out.print("Enter book title to borrow: ");
                        library.borrowBook(sc.nextLine());
                        break;

                    case 3:
                        System.out.print("Enter book title to return: ");
                        library.returnBook(sc.nextLine());
                        break;

                    case 4:
                        LibraryFileHandler.displayFile();
                        break;

                    case 5:
                        LibraryFileHandler.saveToFile(library.getBooks());
                        autoSave.interrupt();
                        System.out.println("Goodbye, " + member.getName() + "!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (BookUnavailableException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}
