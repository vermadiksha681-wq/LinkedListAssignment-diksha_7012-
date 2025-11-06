 /*Problem Statement: Implement a round-robin CPU scheduling algorithm using a circular linked list. 
Each node will represent a process and contain Process ID, Burst Time, and Priority. Implement the following 
functionalities:
Add a new process at the end of the circular list.
Remove a process by Process ID after its execution.
Simulate the scheduling of processes in a round-robin manner with a fixed time quantum.
Display the list of processes in the circular queue after each round.
Calculate and display the average waiting time and turn-around time for all processes.
Hint:
Use a circular linked list to represent a queue of processes.
Each process executes for a fixed time quantum, and then control moves to the next process in the 
circular list.
Maintain the current node as the process being executed, and after each round, update the list to 
simulate execution.
 */

import java.util.*;

class Process {
    int pid;
    int burstTime;
    int priority;
    int remainingTime;
    Process next;

    Process(int pid, int burstTime, int priority) {
        this.pid = pid;
        this.burstTime = burstTime;
        this.priority = priority;
        this.remainingTime = burstTime;
        this.next = null;
    }
}

class RoundRobin {
    Process head = null, tail = null;
    int timeQuantum;

    RoundRobin(int tq) {
        timeQuantum = tq;
    }

    void addProcess(int pid, int burstTime, int priority) {
        Process newProcess = new Process(pid, burstTime, priority);
        if (head == null) {
            head = tail = newProcess;
            tail.next = head;
        } else {
            tail.next = newProcess;
            tail = newProcess;
            tail.next = head;
        }
        System.out.println("Process " + pid + " added.");
    }

    
    void removeProcess(int pid) {
        if (head == null) return;

        Process temp = head, prev = tail;
        do {
            if (temp.pid == pid) {
                if (temp == head) {
                    head = head.next;
                    tail.next = head;
                } else if (temp == tail) {
                    tail = prev;
                    tail.next = head;
                } else {
                    prev.next = temp.next;
                }
                System.out.println("Process " + pid + " completed and removed.");
                if (head == tail && head.pid == pid)
                    head = tail = null;
                return;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
    }

    
    void simulate() {
        if (head == null) {
            System.out.println("No processes to schedule.");
            return;
        }

        Process current = head;
        int currentTime = 0;
        int totalWaitingTime = 0;
        int totalTurnAroundTime = 0;
        int processCount = 0;

        
        Process temp = head;
        do {
            processCount++;
            temp = temp.next;
        } while (temp != head);

        System.out.println("\n--- Starting Round Robin Scheduling ---");
        while (head != null) {
            if (current.remainingTime > 0) {
                System.out.println("\nExecuting Process " + current.pid + " for " +
                        Math.min(timeQuantum, current.remainingTime) + " units");
                if (current.remainingTime > timeQuantum) {
                    current.remainingTime -= timeQuantum;
                    currentTime += timeQuantum;
                } else {
                    currentTime += current.remainingTime;
                    current.remainingTime = 0;
                    totalTurnAroundTime += currentTime;
                    totalWaitingTime += (currentTime - current.burstTime);
                    int pidToRemove = current.pid;
                    current = current.next;
                    removeProcess(pidToRemove);
                    if (head == null) break;
                    displayProcesses();
                    continue;
                }
            }
            current = current.next;
        }

        double avgWaitingTime = (double) totalWaitingTime / processCount;
        double avgTurnAroundTime = (double) totalTurnAroundTime / processCount;

        System.out.println("\nAll processes executed successfully.");
        System.out.println("Average Waiting Time: " + avgWaitingTime);
        System.out.println("Average Turn-Around Time: " + avgTurnAroundTime);
    }

    
    void displayProcesses() {
        if (head == null) {
            System.out.println("No processes left in queue.");
            return;
        }
        Process temp = head;
        System.out.println("\nCurrent Processes in Circular Queue:");
        do {
            System.out.println("PID: " + temp.pid + ", Burst Time: " + temp.burstTime +
                    ", Remaining: " + temp.remainingTime + ", Priority: " + temp.priority);
            temp = temp.next;
        } while (temp != head);
    }
}

public class RoundRobinScheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();
        RoundRobin rr = new RoundRobin(tq);

        while (true) {
            System.out.println("\n1. Add Process  2. Display Processes  3. Simulate Scheduling  4. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter Process ID, Burst Time, Priority: ");
                    rr.addProcess(sc.nextInt(), sc.nextInt(), sc.nextInt());
                }
                case 2 -> rr.displayProcesses();
                case 3 -> rr.simulate();
                case 4 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}