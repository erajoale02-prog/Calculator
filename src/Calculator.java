import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Display calculator heading
        System.out.println("===== JAVA CALCULATOR =====");

        // Ask user for first number
        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        // Ask user for operator
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        // Ask user for second number
        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        double result;

        // Perform calculation
        switch (operator) {

            case '+':
                result = num1 + num2;
                System.out.println("Result: " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        // Close Scanner
        input.close();
    }
}


