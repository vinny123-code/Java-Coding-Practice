import java.util.Scanner;

public class ReverseString {
    public static String reverse(String value) {
        return new StringBuilder(value).reverse().toString();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter text: ");
            System.out.println("Reversed: " + reverse(scanner.nextLine()));
        }
    }
}
