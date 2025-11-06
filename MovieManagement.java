/* Doubly Linked List: Movie Management System
Problem Statement: Implement a movie management system using a doubly linked list. Each node will represent a movie and contain Movie Title, Director, Year of Release, and Rating. Implement the following functionalities:
Add a movie record at the beginning, end, or at a specific position.
Remove a movie record by Movie Title.
Search for a movie record by Director or Rating.
Display all movie records in both forward and reverse order.
Update a movie's Rating based on the Movie Title. */
import java.util.Scanner;

class Movie {
    String title;
    String director;
    int year;
    double rating;
    Movie next;
    Movie prev;

    Movie(String t, String d, int y, double r) {
        title = t;
        director = d;
        year = y;
        rating = r;
        next = null;
        prev = null;
    }
}

class DoublyLinkedList {
    Movie head, tail;

    void addAtBeginning(Movie newMovie) {
        if (head == null) {
            head = tail = newMovie;
        } else {
            newMovie.next = head;
            head.prev = newMovie;
            head = newMovie;
        }
    }

    void addAtEnd(Movie newMovie) {
        if (head == null) {
            head = tail = newMovie;
        } else {
            tail.next = newMovie;
            newMovie.prev = tail;
            tail = newMovie;
        }
    }

    void addAtPosition(Movie newMovie, int pos) {
        if (pos <= 1) {
            addAtBeginning(newMovie);
            return;
        }
        Movie temp = head;
        int count = 1;
        while (temp != null && count < pos - 1) {
            temp = temp.next;
            count++;
        }
        if (temp == null) {
            addAtEnd(newMovie);
        } else {
            newMovie.next = temp.next;
            if (temp.next != null)
                temp.next.prev = newMovie;
            temp.next = newMovie;
            newMovie.prev = temp;
            if (newMovie.next == null)
                tail = newMovie;
        }
    }

    void removeByTitle(String title) {
        Movie temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                if (temp == head && temp == tail) {
                    head = tail = null;
                } else if (temp == head) {
                    head = head.next;
                    head.prev = null;
                } else if (temp == tail) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;
                }
                System.out.println("Deleted Successfully");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Movie not found");
    }

    void searchByDirector(String director) {
        Movie temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.director.equalsIgnoreCase(director)) {
                System.out.println(temp.title + " - " + temp.director + " - " + temp.year + " - " + temp.rating);
                found = true;
            }
            temp = temp.next;
        }
        if (!found)
            System.out.println("No movie found");
    }

    void searchByRating(double rating) {
        Movie temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.rating == rating) {
                System.out.println(temp.title + " - " + temp.director + " - " + temp.year + " - " + temp.rating);
                found = true;
            }
            temp = temp.next;
        }
        if (!found)
            System.out.println("No movie found");
    }

    void updateRating(String title, double newRating) {
        Movie temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                temp.rating = newRating;
                System.out.println("Updated Successfully");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Movie not found");
    }

    void displayForward() {
        Movie temp = head;
        while (temp != null) {
            System.out.println(temp.title + " | " + temp.director + " | " + temp.year + " | " + temp.rating);
            temp = temp.next;
        }
    }

    void displayReverse() {
        Movie temp = tail;
        while (temp != null) {
            System.out.println(temp.title + " | " + temp.director + " | " + temp.year + " | " + temp.rating);
            temp = temp.prev;
        }
    }
}

public class MovieManagement {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addAtEnd(new Movie("Avatar", "James Cameron", 2009, 9.1));
        list.addAtBeginning(new Movie("Inception", "Christopher Nolan", 2010, 9.0));
        list.addAtPosition(new Movie("DDLJ", "Aditya Chopra", 1995, 8.5), 2);

        System.out.println("Forward Display: ");
        list.displayForward();

        System.out.println("\nReverse Display: ");
        list.displayReverse();

        System.out.println("\nSearch by Director 'Christopher Nolan'");
        list.searchByDirector("Christopher Nolan");

        list.updateRating("DDLJ", 9.2);
        System.out.println("\nAfter rating update:");
        list.displayForward();

        list.removeByTitle("Avatar");
        System.out.println("\nAfter delete Avatar:");
        list.displayForward();
    }
}
