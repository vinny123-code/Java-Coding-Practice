import java.util.*;
import java.util.stream.*;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),x=n,s=0; while(x>0){s+=x%10;x/=10;} System.out.println(n>0&&n%s==0);
    }
}
