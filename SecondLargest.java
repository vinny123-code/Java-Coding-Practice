import java.util.*;
import java.util.stream.*;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();Arrays.sort(a);int i=n-2;while(i>=0&&a[i]==a[n-1])i--;System.out.println(i<0?"NONE":a[i]);
    }
}
