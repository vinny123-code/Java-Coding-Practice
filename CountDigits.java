import java.util.*;
import java.util.stream.*;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n=Math.abs(sc.nextLong()); System.out.println(n==0?1:String.valueOf(n).length());
    }
}
