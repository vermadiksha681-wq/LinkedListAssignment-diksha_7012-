/*Problem Statement: Design an online ticket reservation system using a circular linked list, where 
each node represents a booked ticket. Each node will store the following information: Ticket ID, Customer 
Name, Movie Name, Seat Number, and Booking Time. Implement the following functionalities:
Add a new ticket reservation at the end of the circular list.
Remove a ticket by Ticket ID.
Display the current tickets in the list.
Search for a ticket by Customer Name or Movie Name.
Calculate the total number of booked tickets.
 */
import java.util.*;

class Ticket {
    int ticketID;
    String customerName;
    String movieName;
    String seatNo;
    String bookingTime;
    Ticket next;

    Ticket(int id, String customer, String movie, String seat, String time) {
        ticketID = id;
        customerName = customer;
        movieName = movie;
        seatNo = seat;
        bookingTime = time;
        next = null;
    }
}

class TicketCircularLL {
    Ticket head = null;
    Ticket tail = null;

    
    void addTicket(int id, String customer, String movie, String seat, String time) {
        Ticket newTicket = new Ticket(id, customer, movie, seat, time);

        if (head == null) {
            head = newTicket;
            tail = newTicket;
            newTicket.next = head;  
        } else {
            tail.next = newTicket;
            newTicket.next = head;
            tail = newTicket;
        }
        System.out.println("Ticket booked successfully!");
    }

   
    void removeTicket(int id) {
        if (head == null) {
            System.out.println("No tickets to remove!");
            return;
        }

        Ticket temp = head, prev = null;

       
        if (head == tail && head.ticketID == id) {
            head = tail = null;
            System.out.println("Ticket removed successfully!");
            return;
        }

        
        if (head.ticketID == id) {
            tail.next = head.next;
            head = head.next;
            System.out.println("Ticket removed successfully!");
            return;
        }

       
        do {
            prev = temp;
            temp = temp.next;
            if (temp.ticketID == id) {
                prev.next = temp.next;
                if (temp == tail)
                    tail = prev;
                System.out.println("Ticket removed successfully!");
                return;
            }
        } while (temp != head);

        System.out.println("Ticket ID not found!");
    }

   
    void displayTickets() {
        if (head == null) {
            System.out.println("No tickets booked yet!");
            return;
        }

        Ticket temp = head;
        System.out.println("\n--- Current Tickets ---");
        do {
            System.out.println("Ticket ID: " + temp.ticketID + ", Customer: " + temp.customerName +
                    ", Movie: " + temp.movieName + ", Seat: " + temp.seatNo +
                    ", Time: " + temp.bookingTime);
            temp = temp.next;
        } while (temp != head);
    }

    void searchTicket(String key) {
        if (head == null) {
            System.out.println("No tickets booked!");
            return;
        }

        Ticket temp = head;
        boolean found = false;
        do {
            if (temp.customerName.equalsIgnoreCase(key) || temp.movieName.equalsIgnoreCase(key)) {
                System.out.println("Ticket Found → ID: " + temp.ticketID + ", Customer: " + temp.customerName +
                        ", Movie: " + temp.movieName + ", Seat: " + temp.seatNo);
                found = true;
            }
            temp = temp.next;
        } while (temp != head);

        if (!found)
            System.out.println("No ticket found for given name or movie!");
    }

    
    void countTickets() {
        if (head == null) {
            System.out.println("Total Tickets: 0");
            return;
        }

        int count = 0;
        Ticket temp = head;
        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        System.out.println("Total Tickets: " + count);
    }
}

public class OnlineTicket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketCircularLL system = new TicketCircularLL();

        while (true) {
            System.out.println("\n1. Add Ticket  2. Remove Ticket  3. Display Tickets  4. Search Ticket  5. Count Tickets  6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter Ticket ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Movie Name: ");
                    String movie = sc.nextLine();
                    System.out.print("Enter Seat Number: ");
                    String seat = sc.nextLine();
                    System.out.print("Enter Booking Time: ");
                    String time = sc.nextLine();

                    system.addTicket(id, name, movie, seat, time);
                }
                case 2 -> {
                    System.out.print("Enter Ticket ID to remove: ");
                    int id = sc.nextInt();
                    system.removeTicket(id);
                }
                case 3 -> system.displayTickets();
                case 4 -> {
                    System.out.print("Enter Customer or Movie Name to search: ");
                    String key = sc.nextLine();
                    system.searchTicket(key);
                }
                case 5 -> system.countTickets();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}