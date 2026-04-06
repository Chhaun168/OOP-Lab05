import java.io.*;
import java.util.Scanner;

public class Ex5 {

    static Scanner scanner = new Scanner(System.in);

    // ── File helpers ──────────────────────────────────────────────
    static void appendToFile(String filename, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    static void viewFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("  (no records yet)");
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int no = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(no++ + ". " + line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // ── Add methods ───────────────────────────────────────────────
    static void addTeacher() {
        System.out.print("First Name: ");
        String first = scanner.nextLine().trim();
        System.out.print("Last Name: ");
        String last = scanner.nextLine().trim();
        System.out.print("Sex: ");
        String sex = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Subject: ");
        String subject = scanner.nextLine().trim();
        System.out.print("Salary: ");
        String salary = scanner.nextLine().trim();

        String record = "[" + first + " " + last + "][" + sex + "][" + email + "][" + subject + "][" + salary + "$]";
        appendToFile("teacher.txt", record);
        System.out.println("Teacher added successfully.");
    }

    static void addStudent() {
        System.out.print("First Name: ");
        String first = scanner.nextLine().trim();
        System.out.print("Last Name: ");
        String last = scanner.nextLine().trim();
        System.out.print("Sex: ");
        String sex = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Year: ");
        String year = scanner.nextLine().trim();
        System.out.print("Major: ");
        String major = scanner.nextLine().trim();

        String record = "[" + first + " " + last + "][" + sex + "][" + email + "][" + year + "][" + major + "]";
        appendToFile("student.txt", record);
        System.out.println("Student added successfully.");
    }

    static void addSecurityGuard() {
        System.out.print("First Name: ");
        String first = scanner.nextLine().trim();
        System.out.print("Last Name: ");
        String last = scanner.nextLine().trim();
        System.out.print("Sex: ");
        String sex = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Duty: ");
        String duty = scanner.nextLine().trim();

        String record = "[" + first + " " + last + "][" + sex + "][" + email + "][" + duty + "]";
        appendToFile("securityguard.txt", record);
        System.out.println("Security guard added successfully.");
    }

    // ── View all ──────────────────────────────────────────────────
    static void viewAll() {
        System.out.println("\n==== Teacher ====");
        viewFile("teacher.txt");

        System.out.println("\n=========== Student ===========");
        viewFile("student.txt");

        System.out.println("\n=========== Security guard ===========");
        viewFile("securityguard.txt");
    }

    // ── Add new resource menu ─────────────────────────────────────
    static void addNew() {
        System.out.println("\n==== Add new resource ====");
        System.out.println("1. Teacher");
        System.out.println("2. Student");
        System.out.println("3. Security guard");
        System.out.print("Choose an opt: ");

        try {
            int opt = Integer.parseInt(scanner.nextLine().trim());
            switch (opt) {
                case 1: addTeacher(); break;
                case 2: addStudent(); break;
                case 3: addSecurityGuard(); break;
                default: System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    // ── Main ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n==== Menu ===");
            System.out.println("1.   View all");
            System.out.println("2.   Add new");
            System.out.println("3.   Quit");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1: viewAll(); break;
                    case 2: addNew(); break;
                    case 3: System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid option. Please choose 1-3.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }

        } while (choice != 3);

        scanner.close();
    }
}