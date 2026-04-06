import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class Ex2 {

    static List<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void addStudents() {
        int count = 1;
        while (true) {
            System.out.println("Student #" + count + ":");
            System.out.print("Id: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());

            students.add(new Student(id, name, age));
            count++;

            System.out.print("\nDo you want to add more (y/n)?: ");
            String choice = scanner.nextLine().trim();
            if (!choice.equalsIgnoreCase("y")) break;
        }
    }

    public static void printTable() {
        System.out.println("=".repeat(55));
        System.out.printf("| %-4s | %-8s | %-20s | %-5s |%n", "No", "ID", "Name", "Age");
        System.out.println("=".repeat(55));
        int no = 1;
        for (Student s : students) {
            System.out.printf("| %-4d | %-8d | %-20s | %-5d |%n", no++, s.id, s.name, s.age);
        }
        System.out.println("=".repeat(55));
    }

    public static void deleteStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to delete.");
            return;
        }

        printTable();

        List<Integer> idsToDelete = new ArrayList<>();
        int count = 1;

        while (true) {
            System.out.print("Input student #" + count + " ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            idsToDelete.add(id);
            count++;

            System.out.print("Do you want to delete more (y/n)?: ");
            String choice = scanner.nextLine().trim();
            if (!choice.equalsIgnoreCase("y")) break;
        }

        System.out.println();
        for (int id : idsToDelete) {
            boolean found = students.removeIf(s -> s.id == id);
            if (found) {
                System.out.println("Student with ID " + id + " deleted");
            } else {
                System.out.println("Student with ID " + id + " not found!");
            }
        }
    }

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n==== Menu ===");
            System.out.println("1.   Add new students");
            System.out.println("2.   Delete multiple students");
            System.out.println("3.   Quit");
            System.out.print("Choose an opt: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        addStudents();
                        break;
                    case 2:
                        deleteStudents();
                        break;
                    case 3:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 1-3.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }

        } while (choice != 3);

        scanner.close();
    }
}