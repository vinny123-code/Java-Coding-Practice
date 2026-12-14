import java.util.*;
import java.util.stream.*;

public class MaximumSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),best=Integer.MIN_VALUE,cur=0;for(int i=0;i<n;i++){int x=sc.nextInt();cur=Math.max(x,cur+x);best=Math.max(best,cur);}System.out.println(best);
    }
}
