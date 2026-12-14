import java.util.*;
import java.util.stream.*;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),s=0; for(int i=1;i<=n/2;i++)if(n%i==0)s+=i; System.out.println(n>1&&s==n);
    }
}
