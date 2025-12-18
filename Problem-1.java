import java.util.Scanner;

class CalculatorApp {

    double first;
    double second;

    CalculatorApp(double first, double second) {
        this.first = first;
        this.second = second;
    }

    double calculate(String operation) {

        if (operation.equalsIgnoreCase("add")) {
            return first + second;
        } 
        else if (operation.equalsIgnoreCase("subtract")) {
            return first - second;
        } 
        else if (operation.equalsIgnoreCase("multiply")) {
            return first * second;
        } 
        else if (operation.equalsIgnoreCase("divide")) {
            if (second == 0) {
                System.out.println("Division by zero is not allowed");
                return 0;
            }
            return first / second;
        } 
        else {
            System.out.println("Invalid operation");
            return 0;
        }
    }
}

public class Problem1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add/subtract/multiply/divide): ");
        String op = sc.next();

        CalculatorApp calc = new CalculatorApp(a, b);
        double result = calc.calculate(op);

        System.out.println("Result: " + result);
    }
}
