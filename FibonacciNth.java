import java.util.*;
import java.util.stream.*;

public class FibonacciNth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(); long a=0,b=1; for(int i=0;i<n;i++){long t=a+b;a=b;b=t;} System.out.println(a);
    }
}
