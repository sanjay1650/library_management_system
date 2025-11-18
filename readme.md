# Library Management System 📚

## Overview

This project is a Java-based console application designed to manage library operations. It was developed as part of the **Java Developer Internship Task 3**, demonstrating a solid understanding of **Object-Oriented Programming (OOP)** principles.

The system allows a librarian to manage a collection of books and registered users, with specific functionality to issue and return books while tracking their availability status.

## Features

- **Catalog Management:** Add new books and users to the system.
- **Borrowing System:** Users can borrow books if they are available.
- **Return System:** Users can return books, making them available for others.
- **Status Tracking:** The system prevents issuing a book that is already borrowed.
- **View Catalog:** Displays all books with their current status (Available/Borrowed).

## OOP Concepts Applied

This project implements the following key OOP concepts:

- **Encapsulation:** Data hiding is achieved using `private` fields in the `Book` and `User` classes, accessed via `public` getter methods.
- **Class Relationships (HAS-A):** The `Library` class maintains a "HAS-A" relationship with `Book` and `User` objects (Aggregation).
- **Abstraction:** The complexity of issuing and returning books is hidden inside the `Library` class methods.

## Project Structure

The project consists of four main Java files inside the `library_management` package:

1.  **`Book.java`**: Defines the book attributes (ID, Title, Author, Status).
2.  **`User.java`**: Defines the user attributes (ID, Name).
3.  **`Library.java`**: Contains the core logic for storing data and processing transactions (borrow/return).
4.  **`Main.java`**: The entry point that runs the application and tests the features.

## How to Run

1.  Ensure you have Java installed on your machine.
2.  Download or clone this repository.
3.  Navigate to the project folder.
4.  Compile and run the `Main.java` file using an IDE (like Eclipse/VS Code) or the command line:
    ```bash
    javac library_management/*.java
    java library_management.Main
    ```

## Example Output

```text
--- Library Catalog ---
ID: B001 | Title: The Great Gatsby | Author: F. Scott Fitzgerald | Status: Available
ID: B002 | Title: Java Programming | Author: Herbert Schildt | Status: Available

Success: Book 'The Great Gatsby' issued to User ID U001

Error: Book 'The Great Gatsby' is already borrowed.

Success: Book 'The Great Gatsby' has been returned.
```
