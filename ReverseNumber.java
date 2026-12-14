import java.util.*;
import java.util.stream.*;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),r=0; while(n!=0){r=r*10+n%10;n/=10;} System.out.println(r);
    }
}
