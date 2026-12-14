import java.util.*;
import java.util.stream.*;

public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a=sc.nextLine().replaceAll("[^A-Za-z0-9]","").toLowerCase(),b=sc.nextLine().replaceAll("[^A-Za-z0-9]","").toLowerCase();char[]x=a.toCharArray(),y=b.toCharArray();Arrays.sort(x);Arrays.sort(y);System.out.println(Arrays.equals(x,y));
    }
}
