import java.io.*;
import java.util.Scanner;

public class Ex6 {

    static final String FILE_NAME = "user.txt";
    static Scanner scanner = new Scanner(System.in);

    // Each user stored as: firstName|lastName|username|email|password

    static void register() {
        System.out.println("\n==== Register a new user ====");
        System.out.print("First Name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        // Check if username or email already exists
        if (findUser(username) != null || findUser(email) != null) {
            System.out.println("Username or email already exists. Please try again.");
            return;
        }

        String record = firstName + "|" + lastName + "|" + username + "|" + email + "|" + password;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(record);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
            return;
        }

        System.out.println("\nYou are successfully registered~");
    }

    // Returns the user record array if found by username or email, else null
    static String[] findUser(String identifier) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    // parts: [firstName, lastName, username, email, password]
                    if (parts[2].equals(identifier) || parts[3].equals(identifier)) {
                        return parts;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return null;
    }

    static void login() {
        System.out.println("\n==== Login ====");

        while (true) {
            System.out.print("Email or Username: ");
            String identifier = scanner.nextLine().trim();
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            String[] user = findUser(identifier);

            if (user == null || !user[4].equals(password)) {
                System.out.println("User not found. Please try again\n");
                // loop back to try again
            } else {
                // Login success
                System.out.println("=========== User Info ===========");
                System.out.println("Hi " + user[0] + " " + user[1] + ",");
                System.out.println("Your username is: " + user[2]);
                System.out.println("Your email is: " + user[3]);
                break;
            }
        }
    }

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n==== Menu ===");
            System.out.println("1.  Login");
            System.out.println("2.  Register");
            System.out.println("3.  Quit");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1: login(); break;
                    case 2: register(); break;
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