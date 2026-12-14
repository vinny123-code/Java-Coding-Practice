import java.util.*;
import java.util.stream.*;

public class RemoveVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.nextLine().replaceAll("(?i)[aeiou]",""));
    }
}
