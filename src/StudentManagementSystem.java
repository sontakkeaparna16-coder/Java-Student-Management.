import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private final int id;
    private final String name;
    private final String department;
    private final double percentage;

    Student(int id, String name, String department, double percentage) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.percentage = percentage;
    }

    int getId() { return id; }

    void display() {
        System.out.printf("%-8d %-22s %-18s %.2f%%%n",
                id, name, department, percentage);
    }
}

public class StudentManagementSystem {
    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("A student with this ID already exists.");
                return;
            }
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter department: ");
        String department = scanner.nextLine().trim();
        System.out.print("Enter percentage: ");
        double percentage = Double.parseDouble(scanner.nextLine().trim());

        if (percentage < 0 || percentage > 100) {
            System.out.println("Percentage must be between 0 and 100.");
            return;
        }

        students.add(new Student(id, name, department, percentage));
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.printf("%-8s %-22s %-18s %s%n",
                "ID", "Name", "Department", "Percentage");
        for (Student student : students) student.display();
    }

    private static void searchStudent() {
        System.out.print("Enter student ID to search: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Student found:");
                student.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addStudent(); break;
                    case "2": viewStudents(); break;
                    case "3": searchStudent(); break;
                    case "4":
                        System.out.println("Thank you. Exiting.");
                        return;
                    default:
                        System.out.println("Please choose an option from 1 to 4.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid numeric input. Please try again.");
            }
        }
    }
}