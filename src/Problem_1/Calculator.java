package Problem_1;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter value of a and b: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        input.nextLine();

        System.out.println("Enter the operation");
        String op = input.nextLine();

        double res = calculate(a, b, op);
        System.out.println(res);
    }

    private static double calculate(double a, double b, String op) {
        return switch(op){
            case "+" -> a+b;
            case "-" -> a-b;
            case "*" -> a*b;
            case "/" -> a/b;
            default -> throw new IllegalArgumentException("Invalid operation" + op);
         };
    }
}
