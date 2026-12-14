import java.util.*;
import java.util.stream.*;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n=sc.nextLong(); System.out.println(String.valueOf(n*n).endsWith(String.valueOf(n)));
    }
}
