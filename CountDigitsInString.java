import java.util.*;
import java.util.stream.*;

public class CountDigitsInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();System.out.println(s.chars().filter(Character::isDigit).count());
    }
}
