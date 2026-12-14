import java.util.Scanner;

public class PalindromeCheck {
    public static boolean isPalindrome(String value) {
        String normalized = value.replaceAll("[^\\p{Alnum}]", "")
                .toLowerCase();
        int left = 0;
        int right = normalized.length() - 1;
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter text: ");
            String value = scanner.nextLine();
            System.out.println(isPalindrome(value)
                    ? "Palindrome" : "Not a palindrome");
        }
    }
}
