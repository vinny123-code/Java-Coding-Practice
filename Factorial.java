import java.util.Scanner;

public class Factorial {
    public static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative.");
        }

        long result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer (0-20): ");
            int number = scanner.nextInt();
            if (number > 20) {
                System.out.println("Please enter a value from 0 to 20.");
                return;
            }
            System.out.println("Factorial: " + factorial(number));
        }
    }
}
