/*  Circular Linked List: Task Scheduler
Problem Statement: Create a task scheduler using a circular linked list. Each node in the list represents a task with Task ID, Task Name, Priority, and Due Date. Implement the following functionalities:
Add a task at the beginning, end, or at a specific position in the circular list.
Remove a task by Task ID.
View the current task and move to the next task in the circular list.
Display all tasks in the list starting from the head node.
Search for a task by Priority. */
class Task {
    int id;
    String name;
    int priority;
    String dueDate;

    Task next;

    Task(int id, String name, int priority, String date) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.dueDate = date;
        this.next = null;
    }
}

class TaskScheduler {
    Task head = null;
    Task current = null;

    void addEnd(Task newTask) {
        if (head == null) {
            head = newTask;
            head.next = head;
        } else {
            Task temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newTask;
            newTask.next = head;
        }
    }

    void addBeginning(Task newTask) {
        if (head == null) {
            head = newTask;
            head.next = head;
        } else {
            Task temp = head;
            while (temp.next != head)
                temp = temp.next;
            temp.next = newTask;
            newTask.next = head;
            head = newTask;
        }
    }

    void remove(int id) {
        if (head == null)
            return;

        Task temp = head;
        Task prev = null;
        do {
            if (temp.id == id) {
                if (temp == head) {
                    Task last = head;
                    while (last.next != head)
                        last = last.next;
                    head = head.next;
                    last.next = head;
                } else {
                    prev.next = temp.next;
                }
                return;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
    }

    void nextTask() {
        if (current == null)
            current = head;
        System.out.println("Current Task: " + current.name);
        current = current.next;
    }

    void display() {
        if (head == null)
            return;

        Task temp = head;
        do {
            System.out.println(temp.id + " | " + temp.name + " | " + temp.priority + " | " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    void search(int pr) {
        if (head == null)
            return;

        Task temp = head;
        boolean found = false;

        do {
            if (temp.priority == pr) {
                System.out.println(temp.id + " " + temp.name);
                found = true;
            }
            temp = temp.next;
        } while (temp != head);

        if (!found)
            System.out.println("Not Found");
    }
}

public class CircluarTaskSchedule {
    public static void main(String[] args) {

        TaskScheduler ts = new TaskScheduler();

        ts.addEnd(new Task(1, "Coding", 3, "10-Nov-2025"));
        ts.addEnd(new Task(2, "Study", 2, "12-Nov-2025"));
        ts.addBeginning(new Task(3, "Gym", 1, "09-Nov-2025"));

        System.out.println("All Tasks:");
        ts.display();

        System.out.println("\nSearch Priority=2");
        ts.search(2);

        System.out.println("\nNext Task (Scheduler Running):");
        ts.nextTask();
        ts.nextTask();
        ts.nextTask();

        System.out.println("\nRemove Task id=2");
        ts.remove(2);

        System.out.println("\nAfter Delete:");
        ts.display();
    }
}
