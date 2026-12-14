import java.util.Scanner;

public class Fibonacci {
    public static void printSequence(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count must be non-negative.");
        }

        long first = 0;
        long second = 1;
        for (int i = 0; i < count; i++) {
            System.out.print(first);
            if (i < count - 1) {
                System.out.print(" ");
            }
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("How many Fibonacci numbers? ");
            printSequence(scanner.nextInt());
        }
    }
}
