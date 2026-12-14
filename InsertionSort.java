import java.util.*;
import java.util.stream.*;

public class InsertionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();for(int i=1;i<n;i++){int x=a[i],j=i-1;while(j>=0&&a[j]>x)a[j+1]=a[j--];a[j+1]=x;}System.out.println(Arrays.toString(a));
    }
}
