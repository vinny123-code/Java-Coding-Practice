import java.util.*;
import java.util.stream.*;

public class MinimumArrayElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),m=Integer.MAX_VALUE;for(int i=0;i<n;i++)m=Math.min(m,sc.nextInt());System.out.println(m);
    }
}
