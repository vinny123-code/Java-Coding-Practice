import java.util.*;
import java.util.stream.*;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(), x=n, sum=0, d=String.valueOf(n).length(); while(x>0){int r=x%10; sum+=Math.pow(r,d); x/=10;} System.out.println(sum==n);
    }
}
