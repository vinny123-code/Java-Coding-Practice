import java.util.*;
import java.util.stream.*;

public class KthLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),k=sc.nextInt();int[]a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();Arrays.sort(a);System.out.println(k<1||k>n?"NONE":a[n-k]);
    }
}
