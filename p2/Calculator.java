import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first integer: ");
        int a = scanner.nextInt();

        System.out.println("Enter second integer: ");
        int b = scanner.nextInt();

        System.out.println("Enter an operator (+, -, *, /): ");
        char ch = scanner.next().charAt(0);

        if (ch == '+') {
            System.out.println("Result: " + (a + b));
        } else if (ch == '-') {
            System.out.println("Result: " + (a - b));
        } else if (ch == '*') {
            System.out.println("Result: " + (a * b));
        } else if (ch == '/') {
            if (b == 0) {
                System.out.println("Cannot divide by zero.");
            } else {
                System.out.println("Result: " + ((double) a / b));
            }
        } else {
            System.out.println("Invalid operator.");
        }
        scanner.close();
    }
}