package library_management;

public class main {
	public static void main(String[] args) {
        Library myLibrary = new Library();

        Book b1 = new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald");
        Book b2 = new Book("B002", "Java Programming", "Herbert Schildt");
        Book b3 = new Book("B003", "Clean Code", "Robert C. Martin");

        User u1 = new User("U001", "Alice");
        User u2 = new User("U002", "Bob");

        myLibrary.addBook(b1);
        myLibrary.addBook(b2);
        myLibrary.addBook(b3);
        myLibrary.addUser(u1);
        myLibrary.addUser(u2);

        myLibrary.displayBooks();

        myLibrary.borrowBook("B001", "U001");
        
        myLibrary.borrowBook("B001", "U002");

        myLibrary.displayBooks();

        myLibrary.returnBook("B001");

        myLibrary.displayBooks();
    }

}
