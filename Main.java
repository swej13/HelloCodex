import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Swejal! My first project using OpenAI Codex.");

        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        Double firstNumber = readNumber(scanner, "Enter the first number: ");
        if (firstNumber == null) {
            return;
        }

        System.out.print("Enter an operation (+, -, *, /): ");
        if (!scanner.hasNext()) {
            System.out.println("Input ended before an operation was entered.");
            return;
        }
        String operation = scanner.next();
        if (!isSupportedOperation(operation)) {
            System.out.println("Unsupported operation '" + operation + "'. Use +, -, *, or /.");
            return;
        }

        Double secondNumber = readNumber(scanner, "Enter the second number: ");
        if (secondNumber == null) {
            return;
        }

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
                    // The operation is validated before reaching this switch.
                    throw new IllegalStateException("Validated operation was not handled.");
            }
            System.out.println("Result: " + result);
        } catch (ArithmeticException exception) {
            System.out.println("Calculation error: " + exception.getMessage());
        }
    }

    private static Double readNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNext()) {
            System.out.println("Input ended before a number was entered.");
            return null;
        }
        if (!scanner.hasNextDouble()) {
            String invalidInput = scanner.next();
            System.out.println("Invalid number '" + invalidInput + "'. Please enter a finite numeric value.");
            return null;
        }

        double number = scanner.nextDouble();
        if (!Double.isFinite(number)) {
            System.out.println("Invalid number. Please enter a finite numeric value.");
            return null;
        }
        return number;
    }

    private static boolean isSupportedOperation(String operation) {
        return operation.equals("+") || operation.equals("-")
                || operation.equals("*") || operation.equals("/");
    }
}
