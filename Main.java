import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Swejal! My first project using OpenAI Codex.");

        Calculator calculator = new Calculator();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            double firstNumber = scanner.nextDouble();

            System.out.print("Enter an operation (+, -, *, /): ");
            String operation = scanner.next();

            System.out.print("Enter the second number: ");
            double secondNumber = scanner.nextDouble();

            try {
                double result;
                switch (operation) {
                    case "+":
                        result = calculator.add(firstNumber, secondNumber);
                        break;
                    case "-":
                        result = calculator.subtract(firstNumber, secondNumber);
                        break;
                    case "*":
                        result = calculator.multiply(firstNumber, secondNumber);
                        break;
                    case "/":
                        result = calculator.divide(firstNumber, secondNumber);
                        break;
                    default:
                        System.out.println("Unknown operation: " + operation);
                        return;
                }
                System.out.println("Result: " + result);
            } catch (ArithmeticException exception) {
                System.out.println(exception.getMessage());
            }
        } catch (java.util.InputMismatchException exception) {
            System.out.println("Please enter valid numbers and an operation.");
        }
    }
}
