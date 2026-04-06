import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex4 {

    static final String FILE_NAME = "data.txt";
    static List<String> lines = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    // Load lines from file into list
    static void loadFromFile() {
        lines.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Save list back to file
    static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    static void viewNote() {
        loadFromFile();
        System.out.println("\n==== View note ====");
        System.out.println("*".repeat(28));
        if (lines.isEmpty()) {
            System.out.println("(Note is empty)");
        } else {
            for (int i = 0; i < lines.size(); i++) {
                System.out.println((i + 1) + "| " + lines.get(i));
            }
        }
        System.out.println("*".repeat(28));
    }

    static void editNote() {
        loadFromFile();
        System.out.println("\n==== Edit following note ====");
        System.out.println("*".repeat(28));
        if (lines.isEmpty()) {
            System.out.println("(Note is empty)");
        } else {
            for (int i = 0; i < lines.size(); i++) {
                System.out.println((i + 1) + "| " + lines.get(i));
            }
        }
        System.out.println("*".repeat(28));

        System.out.println("1.   Append new line");
        System.out.println("2.   Update at line");
        System.out.println("3.   Delete line");
        System.out.print("Choose an opt: ");

        try {
            int opt = Integer.parseInt(scanner.nextLine().trim());

            switch (opt) {
                case 1: // Append
                    int newLineNum = lines.size() + 1;
                    System.out.print("Input a string for line #" + newLineNum + ": ");
                    String newLine = scanner.nextLine();
                    lines.add(newLine);
                    saveToFile();
                    System.out.println("Line #" + newLineNum + " is appended to the note.");
                    break;

                case 2: // Update
                    System.out.print("Update line number: ");
                    int updateIdx = Integer.parseInt(scanner.nextLine().trim());
                    if (updateIdx < 1 || updateIdx > lines.size()) {
                        System.out.println("Invalid line number.");
                    } else {
                        System.out.print("Input new string for line #" + updateIdx + ": ");
                        String updatedLine = scanner.nextLine();
                        lines.set(updateIdx - 1, updatedLine);
                        saveToFile();
                        System.out.println("Line #" + updateIdx + " is updated.");
                    }
                    break;

                case 3: // Delete
                    System.out.print("Delete line number: ");
                    int deleteIdx = Integer.parseInt(scanner.nextLine().trim());
                    if (deleteIdx < 1 || deleteIdx > lines.size()) {
                        System.out.println("Invalid line number.");
                    } else {
                        lines.remove(deleteIdx - 1);
                        saveToFile();
                        System.out.println("Line #" + deleteIdx + " is deleted.");
                    }
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n==== Menu ===");
            System.out.println("1.   View my note");
            System.out.println("2.   Edit");
            System.out.println("3.   Quit");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1: viewNote(); break;
                    case 2: editNote(); break;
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