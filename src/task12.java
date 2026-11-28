import java.util.Scanner;

public class task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1 = sc.nextDouble();
        char operator = sc.next().charAt(0);
        double num2 = sc.nextDouble();

        double result = 0;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Division by zero");
                    return;
                }
                result = num1 / num2;
                break;

            default:
                System.out.println("Invalid operator");
                return;
        }

        if (result == (long) result) {
            System.out.println((long) result);
        } else {
            System.out.println(result);
        }
    }
}