import java.util.*;
import java.util.stream.*;

public class RemovePunctuation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.nextLine().replaceAll("[\\p{Punct}]",""));
    }
}
