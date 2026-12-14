import java.util.*;
import java.util.stream.*;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();int x=sc.nextInt(),k=-1;for(int i=0;i<n;i++)if(a[i]==x){k=i;break;}System.out.println(k);
    }
}
