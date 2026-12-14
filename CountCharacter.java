import java.util.*;
import java.util.stream.*;

public class CountCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();char target=sc.nextLine().charAt(0);long c=s.chars().filter(x->x==target).count();System.out.println(c);
    }
}
