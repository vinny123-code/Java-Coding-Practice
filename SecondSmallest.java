import java.util.*;
import java.util.stream.*;

public class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();Arrays.sort(a);int i=1;while(i<n&&a[i]==a[0])i++;System.out.println(i==n?"NONE":a[i]);
    }
}
