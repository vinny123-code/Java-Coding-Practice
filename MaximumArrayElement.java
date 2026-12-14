import java.util.*;
import java.util.stream.*;

public class MaximumArrayElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),m=Integer.MIN_VALUE;for(int i=0;i<n;i++)m=Math.max(m,sc.nextInt());System.out.println(m);
    }
}
