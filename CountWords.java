import java.util.*;
import java.util.stream.*;

public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine().trim();System.out.println(s.isEmpty()?0:s.split("\\s+").length);
    }
}
