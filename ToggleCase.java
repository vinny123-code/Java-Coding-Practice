import java.util.*;
import java.util.stream.*;

public class ToggleCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();StringBuilder b=new StringBuilder();for(char c:s.toCharArray())b.append(Character.isUpperCase(c)?Character.toLowerCase(c):Character.toUpperCase(c));System.out.println(b);
    }
}
