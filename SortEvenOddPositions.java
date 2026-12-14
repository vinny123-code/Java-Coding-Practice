import java.util.*;
import java.util.stream.*;

public class SortEvenOddPositions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[]a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();for(int i=0;i<n;i+=2)for(int j=i+2;j<n;j+=2)if(a[i]>a[j]){int t=a[i];a[i]=a[j];a[j]=t;}System.out.println(Arrays.toString(a));
    }
}
