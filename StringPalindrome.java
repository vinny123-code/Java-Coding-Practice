import java.util.*;
import java.util.stream.*;

public class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();String r=new StringBuilder(s).reverse().toString();System.out.println(s.equalsIgnoreCase(r));
    }
}
