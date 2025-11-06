/*  Doubly Linked List: Library Management System
Problem Statement: Design a library management system using a doubly linked list. Each node represents a book and contains the following attributes: Book Title, Author, Genre, Book ID, and Availability Status. Implement the following functionalities:
Add a new book at the beginning, end, or at a specific position.
Remove a book by Book ID.
Search for a book by Book Title or Author.
Update a book’s Availability Status.
Display all books in forward and reverse order.
Count the total number of books in the library.
Hint:
Use a doubly linked list with two pointers (next and prev) in each node to facilitate traversal in both directions.
Ensure that when removing a book, both the next and prev pointers are correctly updated.
Displaying in reverse order will require traversal from the last node using prev pointers. */

import java.util.*;
class Book {
    String title;
    String author;
    String genre;
    int bookId;
    boolean isAvailable;
    Book next, prev;
    Book(String title, String author, String genre, int bookId, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.bookId = bookId;
        this.isAvailable = isAvailable;
        this.next = null;
        this.prev = null;
    }
}
class Library {
    Book head = null;
    Book tail = null;
    Scanner sc = new Scanner(System.in);

    
    void addAtBeginning(String title, String author, String genre, int id, boolean available) {
        Book newBook = new Book(title, author, genre, id, available);
        if (head == null) {
            head = tail = newBook;
        } else {
            newBook.next = head;
            head.prev = newBook;
            head = newBook;
        }
        System.out.println("Book added at beginning.");
    }

    
    void addAtEnd(String title, String author, String genre, int id, boolean available) {
        Book newBook = new Book(title, author, genre, id, available);
        if (head == null) {
            head = tail = newBook;
        } else {
            tail.next = newBook;
            newBook.prev = tail;
            tail = newBook;
        }
        System.out.println("Book added at end.");
    }

    
    void addAtPosition(int pos, String title, String author, String genre, int id, boolean available) {
        if (pos == 1) {
            addAtBeginning(title, author, genre, id, available);
            return;
        }

        Book newBook = new Book(title, author, genre, id, available);
        Book temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++)
            temp = temp.next;

        if (temp == null) {
            System.out.println("Position out of range.");
            return;
        }

        newBook.next = temp.next;
        newBook.prev = temp;

        if (temp.next != null)
            temp.next.prev = newBook;
        else
            tail = newBook;

        temp.next = newBook;
        System.out.println("Book added at position " + pos);
    }

    
    void removeById(int id) {
        if (head == null) {
            System.out.println("Library is empty.");
            return;
        }

        Book temp = head;

        while (temp != null && temp.bookId != id)
            temp = temp.next;

        if (temp == null) {
            System.out.println("Book not found.");
            return;
        }

        if (temp == head)
            head = head.next;
        if (temp == tail)
            tail = tail.prev;
        if (temp.prev != null)
            temp.prev.next = temp.next;
        if (temp.next != null)
            temp.next.prev = temp.prev;

        System.out.println("Book removed successfully.");
    }

    
    void searchByTitle(String title) {
        Book temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                displayBook(temp);
                found = true;
            }
            temp = temp.next;
        }
        if (!found)
            System.out.println("No book found with given title.");
    }

    
    void searchByAuthor(String author) {
        Book temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.author.equalsIgnoreCase(author)) {
                displayBook(temp);
                found = true;
            }
            temp = temp.next;
        }
        if (!found)
            System.out.println("No book found with given author.");
    }

  
    void updateAvailability(int id, boolean status) {
        Book temp = head;
        while (temp != null) {
            if (temp.bookId == id) {
                temp.isAvailable = status;
                System.out.println("Availability updated successfully.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Book not found.");
    }

    void displayForward() {
        if (head == null) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nBooks in Library (Forward):");
        Book temp = head;
        while (temp != null) {
            displayBook(temp);
            temp = temp.next;
        }
    }

    
    void displayReverse() {
        if (tail == null) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nBooks in Library (Reverse):");
        Book temp = tail;
        while (temp != null) {
            displayBook(temp);
            temp = temp.prev;
        }
    }

    
    void countBooks() {
        int count = 0;
        Book temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        System.out.println("Total number of books: " + count);
    }

   
    void displayBook(Book b) {
        System.out.println("ID: " + b.bookId + ", Title: " + b.title + ", Author: " + b.author +
                ", Genre: " + b.genre + ", Available: " + (b.isAvailable ? "Yes" : "No"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n1.Add at Beginning  2.Add at End  3.Add at Position  4.Remove by ID");
            System.out.println("5.Search by Title  6.Search by Author  7.Update Availability");
            System.out.println("8.Display Forward  9.Display Reverse  10.Count Books  11.Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter Title, Author, Genre, ID, Availability(true/false): ");
                    lib.addAtBeginning(sc.next(), sc.next(), sc.next(), sc.nextInt(), sc.nextBoolean());
                }
                case 2 -> {
                    System.out.print("Enter Title, Author, Genre, ID, Availability(true/false): ");
                    lib.addAtEnd(sc.next(), sc.next(), sc.next(), sc.nextInt(), sc.nextBoolean());
                }
                case 3 -> {
                    System.out.print("Enter Position, Title, Author, Genre, ID, Availability(true/false): ");
                    lib.addAtPosition(sc.nextInt(), sc.next(), sc.next(), sc.next(), sc.nextInt(), sc.nextBoolean());
                }
                case 4 -> {
                    System.out.print("Enter Book ID to remove: ");
                    lib.removeById(sc.nextInt());
                }
                case 5 -> {
                    System.out.print("Enter Book Title: ");
                    lib.searchByTitle(sc.next());
                }
                case 6 -> {
                    System.out.print("Enter Author Name: ");
                    lib.searchByAuthor(sc.next());
                }
                case 7 -> {
                    System.out.print("Enter Book ID and new Availability(true/false): ");
                    lib.updateAvailability(sc.nextInt(), sc.nextBoolean());
                }
                case 8 -> lib.displayForward();
                case 9 -> lib.displayReverse();
                case 10 -> lib.countBooks();
                case 11 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
