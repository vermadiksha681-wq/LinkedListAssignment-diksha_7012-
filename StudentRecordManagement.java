/* 1. Singly Linked List: Student Record Management
Problem Statement: Create a program to manage student records using a singly linked list. Each node will store information about a student, including their Roll Number, Name, Age, and Grade. Implement the following operations:
Add a new student record at the beginning, end, or at a specific position.
Delete a student record by Roll Number.
Search for a student record by Roll Number.
Display all student records.
Update a student's grade based on their Roll Number. */
import java.util.Scanner;
class Student {
    int rollNo;
    String name;
    int age;
    char grade;
    Student next; 

    public Student(int rollNo, String name, int age, char grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.next = null;
    }
}

class StudentLinkedList {
    Student head = null;
    public void addAtBeginning(int rollNo, String name, int age, char grade) {
        Student newStudent = new Student(rollNo, name, age, grade);
        newStudent.next = head;
        head = newStudent;
        System.out.println("Student added at the beginning!");
    }
    public void addAtEnd(int rollNo, String name, int age, char grade) {
        Student newStudent = new Student(rollNo, name, age, grade);
        if (head == null) {
            head = newStudent;
        } else {
            Student temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newStudent;
        }
        System.out.println("Student added at the end!");
    }
    public void addAtPosition(int position, int rollNo, String name, int age, char grade) {
        if (position == 1) {
            addAtBeginning(rollNo, name, age, grade);
            return;
        }

        Student newStudent = new Student(rollNo, name, age, grade);
        Student temp = head;
        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Position out of range!");
        } else {
            newStudent.next = temp.next;
            temp.next = newStudent;
            System.out.println("Student added at position " + position + "!");
        }
    }
    public void deleteByRollNo(int rollNo) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.rollNo == rollNo) {
            head = head.next;
            System.out.println("Student deleted successfully!");
            return;
        }
        Student temp = head;
        while (temp.next != null && temp.next.rollNo != rollNo) {
            temp = temp.next;
        }

        if (temp.next == null) {
          
            System.out.println("Student with Roll No " + rollNo + " not found!");
        } else {
            temp.next = temp.next.next;
            System.out.println("Student deleted successfully!");
        }
    }
    public void searchByRollNo(int rollNo) {
        Student temp = head;
        while (temp != null) {
            if (temp.rollNo == rollNo) {
                System.out.println("\n--- Student Found ---");
                System.out.println("Roll No: " + temp.rollNo);
                System.out.println("Name: " + temp.name);
                System.out.println("Age: " + temp.age);
                System.out.println("Grade: " + temp.grade);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student with Roll No " + rollNo + " not found!");
    }
    public void updateGrade(int rollNo, char newGrade) {
        Student temp = head;
        while (temp != null) {
            if (temp.rollNo == rollNo) {
                temp.grade = newGrade;
                System.out.println("Grade updated successfully!");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student with Roll No " + rollNo + " not found!");
    }
    public void displayAll() {
        if (head == null) {
            System.out.println("No student records found!");
            return;
        }
        System.out.println("\n--- Student Records ---");
        Student temp = head;
        while (temp != null) {
            System.out.println("Roll No: " + temp.rollNo + ", Name: " + temp.name + ", Age: " + temp.age + ", Grade: " + temp.grade);
            temp = temp.next;
        }
    }
}
public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentLinkedList list = new StudentLinkedList();
        int choice;
        do {
            System.out.println("\n===== Student Record Management =====");
            System.out.println("1. Add Student at Beginning");
            System.out.println("2. Add Student at End");
            System.out.println("3. Add Student at Specific Position");
            System.out.println("4. Delete Student by Roll Number");
            System.out.println("5. Search Student by Roll Number");
            System.out.println("6. Display All Students");
            System.out.println("7. Update Student Grade");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No, Name, Age, Grade: ");
                    int r1 = sc.nextInt();
                    String n1 = sc.next();
                    int a1 = sc.nextInt();
                    char g1 = sc.next().charAt(0);
                    list.addAtBeginning(r1, n1, a1, g1);
                    break;
                case 2:
                    System.out.print("Enter Roll No, Name, Age, Grade: ");
                    int r2 = sc.nextInt();
                    String n2 = sc.next();
                    int a2 = sc.nextInt();
                    char g2 = sc.next().charAt(0);
                    list.addAtEnd(r2, n2, a2, g2);
                    break;
                case 3:
                    System.out.print("Enter Position, Roll No, Name, Age, Grade: ");
                    int pos = sc.nextInt();
                    int r3 = sc.nextInt();
                    String n3 = sc.next();
                    int a3 = sc.nextInt();
                    char g3 = sc.next().charAt(0);
                    list.addAtPosition(pos, r3, n3, a3, g3);
                    break;
                case 4:
                    System.out.print("Enter Roll No to delete: ");
                    int delRoll = sc.nextInt();
                    list.deleteByRollNo(delRoll);
                    break;
                case 5:
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();
                    list.searchByRollNo(searchRoll);
                    break;
                case 6:
                    list.displayAll();
                    break;
                case 7:
                    System.out.print("Enter Roll No and New Grade: ");
                    int rollU = sc.nextInt();
                    char gradeU = sc.next().charAt(0);
                    list.updateGrade(rollU, gradeU);
                    break;
                case 8:
                    System.out.println("Exiting+");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}
