import java.util.*;
import java.util.stream.*;

public class LeastCommonMultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a=sc.nextLong(),b=sc.nextLong(),x=a,y=b; while(y!=0){long t=x%y;x=y;y=t;} System.out.println(a==0||b==0?0:Math.abs(a/x*b));
    }
}
