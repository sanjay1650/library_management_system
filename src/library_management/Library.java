package library_management;
import java.util.ArrayList;
import java.util.List;
public class Library {
	private List<Book> books;
    private List<User> users;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void displayBooks() {
        System.out.println("\n--- Library Catalog ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void borrowBook(String bookId, String userId) {
        Book bookToBorrow = null;
        
        for (Book b : books) {
            if (b.getId().equals(bookId)) {
                bookToBorrow = b;
                break;
            }
        }

        if (bookToBorrow != null) {
            if (!bookToBorrow.isBorrowed()) {
                bookToBorrow.borrowBook();
                System.out.println("\nSuccess: Book '" + bookToBorrow.getTitle() + "' issued to User ID " + userId);
            } else {
                System.out.println("\nError: Book '" + bookToBorrow.getTitle() + "' is already borrowed.");
            }
        } else {
            System.out.println("\nError: Book with ID " + bookId + " not found.");
        }
    }

    public void returnBook(String bookId) {
        Book bookToReturn = null;

        for (Book b : books) {
            if (b.getId().equals(bookId)) {
                bookToReturn = b;
                break;
            }
        }

        if (bookToReturn != null) {
            if (bookToReturn.isBorrowed()) {
                bookToReturn.returnBook();
                System.out.println("\nSuccess: Book '" + bookToReturn.getTitle() + "' has been returned.");
            } else {
                System.out.println("\nMessage: This book was not borrowed.");
            }
        } else {
            System.out.println("\nError: Book with ID " + bookId + " not found.");
        }
    }

}
