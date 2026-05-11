import java.util.Scanner;

public class Calculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    // Returns the remainder of a divided by b
    public static double modulo(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot modulo by zero");
        }
        return a % b;
    }

    // Returns base raised to the power of exponent
    public static double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    // Returns the square root of a (first argument is used; second is ignored)
    public static double squareRoot(double a) {
        if (a < 0) {
            throw new ArithmeticException("Cannot take square root of a negative number");
        }
        return Math.sqrt(a);
    }

    // Returns what 'percent'% of 'value' is
    public static double percentage(double value, double percent) {
        return (value * percent) / 100.0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Simple Calculator =====");
        System.out.println("Operators: +  -  *  /  %  ^  s(sqrt)  p(percent)");
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /, %, ^, s, p): ");
        char operator = scanner.next().charAt(0);

        double num2 = 0;
        boolean needsSecond = (operator != 's');
        if (needsSecond) {
            System.out.print("Enter second number: ");
            num2 = scanner.nextDouble();
        }

        double result;
        switch (operator) {
            case '+':
                result = add(num1, num2);
                System.out.printf("%.2f + %.2f = %.2f%n", num1, num2, result);
                break;
            case '-':
                result = subtract(num1, num2);
                System.out.printf("%.2f - %.2f = %.2f%n", num1, num2, result);
                break;
            case '*':
                result = multiply(num1, num2);
                System.out.printf("%.2f * %.2f = %.2f%n", num1, num2, result);
                break;
            case '/':
                result = divide(num1, num2);
                System.out.printf("%.2f / %.2f = %.2f%n", num1, num2, result);
                break;
            case '%':
                result = modulo(num1, num2);
                System.out.printf("%.2f %% %.2f = %.2f%n", num1, num2, result);
                break;
            case '^':
                result = power(num1, num2);
                System.out.printf("%.2f ^ %.2f = %.2f%n", num1, num2, result);
                break;
            case 's':
                result = squareRoot(num1);
                System.out.printf("sqrt(%.2f) = %.2f%n", num1, result);
                break;
            case 'p':
                result = percentage(num1, num2);
                System.out.printf("%.2f%% of %.2f = %.2f%n", num2, num1, result);
                break;
            default:
                System.out.println("Invalid operator!");
                scanner.close();
                return;
        }

        scanner.close();
    }
}
