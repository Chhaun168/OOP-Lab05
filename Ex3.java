import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Base class
abstract class Shape {
    public abstract void display();
}

// Line class
class Line extends Shape {
    int length;

    public Line(int length) {
        this.length = length;
    }

    @Override
    public void display() {
        System.out.println("length: " + length);
        for (int i = 0; i < length; i++) {
            System.out.print("_");
        }
        System.out.println();
    }
}

// Rectangle class
class Rectangle extends Shape {
    int width, height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void display() {
        System.out.println("Width: " + width + ", Height: " + height);
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 || i == height - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(j == 0 || j == width - 1 ? "*" : " ");
                }
            }
            System.out.println();
        }
    }
}

// Triangle class
class Triangle extends Shape {
    int base;

    public Triangle(int base) {
        this.base = base;
    }

    @Override
    public void display() {
        System.out.println("base: " + base);
        for (int i = 1; i <= base; i++) {
            // spaces for centering
            for (int s = 0; s < base - i; s++) System.out.print(" ");
            // stars
            for (int j = 0; j < (2 * i - 1); j++) System.out.print("*");
            System.out.println();
        }
    }
}

public class Ex3 {

    static List<Line> lines = new ArrayList<>();
    static List<Rectangle> rectangles = new ArrayList<>();
    static List<Triangle> triangles = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void viewAllLines() {
        if (lines.isEmpty()) {
            System.out.println("No lines found.");
            return;
        }
        System.out.println("==== List all lines ====");
        for (int i = 0; i < lines.size(); i++) {
            System.out.print((i + 1) + ". ");
            lines.get(i).display();
            System.out.println();
        }
    }

    public static void viewAllRectangles() {
        if (rectangles.isEmpty()) {
            System.out.println("No rectangles found.");
            return;
        }
        System.out.println("==== List all rectangles ====");
        for (int i = 0; i < rectangles.size(); i++) {
            System.out.print((i + 1) + ". ");
            rectangles.get(i).display();
            System.out.println();
        }
    }

    public static void viewAllTriangles() {
        if (triangles.isEmpty()) {
            System.out.println("No triangles found.");
            return;
        }
        System.out.println("==== List all triangles ====");
        for (int i = 0; i < triangles.size(); i++) {
            System.out.print((i + 1) + ". ");
            triangles.get(i).display();
            System.out.println();
        }
    }

    public static void addNewShape() {
        System.out.println("\n==== Add new shape ====");
        System.out.println("Select a shape:");
        System.out.println("1.  Line");
        System.out.println("2.  Rectangle");
        System.out.println("3.  Triangle");
        System.out.print("Choose an opt: ");

        try {
            int shapeChoice = Integer.parseInt(scanner.nextLine().trim());
            switch (shapeChoice) {
                case 1:
                    System.out.print("Input length: ");
                    int length = Integer.parseInt(scanner.nextLine().trim());
                    lines.add(new Line(length));
                    System.out.println("Line added!");
                    break;
                case 2:
                    System.out.print("Input width: ");
                    int width = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Input height: ");
                    int height = Integer.parseInt(scanner.nextLine().trim());
                    rectangles.add(new Rectangle(width, height));
                    System.out.println("Rectangle added!");
                    break;
                case 3:
                    System.out.print("Input base: ");
                    int base = Integer.parseInt(scanner.nextLine().trim());
                    triangles.add(new Triangle(base));
                    System.out.println("Triangle added!");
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
            System.out.println("1.   View all lines");
            System.out.println("2.   View all rectangles");
            System.out.println("3.   View all triangles");
            System.out.println("4.   Add a new shape");
            System.out.println("5.   Quit");
            System.out.print("Choose an opt: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1: viewAllLines(); break;
                    case 2: viewAllRectangles(); break;
                    case 3: viewAllTriangles(); break;
                    case 4: addNewShape(); break;
                    case 5: System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid option. Please choose 1-5.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }

        } while (choice != 5);

        scanner.close();
    }
}