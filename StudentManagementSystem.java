
import java.util.*;

// Student class to store individual student details
class Student {

    // Private variables to implement encapsulation
    private int id;
    private String name;
    private int marks;

    // Constructor to initialize student details
    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getter methods to access private variables
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    // Setter methods to update student details
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    // Calculate student grade based on marks
    public String calculateGrade() {
        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "Fail";
    }

    // Display student information
    public void displayStudent() {
        System.out.println("----------------------------");
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}

// Main class of the Student Management System
public class StudentManagementSystem {

    // Scanner to accept user input
    static Scanner sc = new Scanner(System.in);

    // ArrayList to store student objects
    static ArrayList<Student> students = new ArrayList<>();

    // Main method - program execution starts here
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            // Perform operation based on user choice
            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Method to add a new student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Check whether the ID already exists
        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (0-100): ");
        int marks = sc.nextInt();

        // Validate marks
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        // Create and store a new student object
        Student student = new Student(id, name, marks);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    // Method to display all student records
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\n===== STUDENT DETAILS =====");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Method to search for a student using ID
    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student student = findStudent(id);

        if (student != null) {
            student.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Method to update existing student information
    static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        // Update student details using setter methods
        student.setName(name);
        student.setMarks(marks);

        System.out.println("Student updated successfully!");
    }

    // Method to delete a student record
    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student student = findStudent(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Reusable method to find a student by ID
    static Student findStudent(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }
}
