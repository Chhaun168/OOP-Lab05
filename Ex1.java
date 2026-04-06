import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

class MyDate {

    // Method 1: Get current date and time
    public String getCurrentDate() {
        SimpleDateFormat format = new SimpleDateFormat("dd-M-yyyy HH:mm:ss");
        Date now = new Date();
        return format.format(now);
    }

    // Method 2: Calculate days between two dates
    public long calculateDaysBtwDates(String date1Str, String date2Str) throws Exception {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        Date date1 = format.parse(date1Str);
        Date date2 = format.parse(date2Str);
        long milliseconds = Math.abs(date2.getTime() - date1.getTime());
        return milliseconds / (1000 * 60 * 60 * 24);
    }

    // Method 3: Find the day of the week
    public String findDay(String dateStr) throws Exception {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        Date date = format.parse(dateStr);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        return days[dayOfWeek - 1];
    }
}

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyDate myDate = new MyDate();
        int choice = 0;

        do {
            System.out.println("\n==== Menu ===");
            System.out.println("1.  Current date and time");
            System.out.println("2.  Calculate days btw two dates");
            System.out.println("3.  Find the day of the week");
            System.out.println("4.  Quit");
            System.out.print("Choose an opt: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        System.out.println("Current datetime is: " + myDate.getCurrentDate());
                        break;

                    case 2:
                        System.out.print("First date (dd/mm/yyyy): ");
                        String date1 = scanner.nextLine().trim();
                        System.out.print("Second date (dd/mm/yyyy): ");
                        String date2 = scanner.nextLine().trim();
                        long days = myDate.calculateDaysBtwDates(date1, date2);
                        System.out.println("Difference between two dates is: " + days + " days");
                        break;

                    case 3:
                        System.out.print("Input a date: ");
                        String dateInput = scanner.nextLine().trim();
                        String day = myDate.findDay(dateInput);
                        System.out.println("The day is: " + day);
                        break;

                    case 4:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 1-4.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + ". Please use dd/MM/yyyy format.");
            }

        } while (choice != 4);

        scanner.close();
    }
}