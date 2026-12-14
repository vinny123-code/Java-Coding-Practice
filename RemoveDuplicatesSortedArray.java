import java.util.*;
import java.util.stream.*;

public class RemoveDuplicatesSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();int k=0;for(int x:a)if(k==0||a[k-1]!=x)a[k++]=x;System.out.println(Arrays.toString(Arrays.copyOf(a,k)));
    }
}
