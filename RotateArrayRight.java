import java.util.*;
import java.util.stream.*;

public class RotateArrayRight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();int k=sc.nextInt();if(n>0){k=Math.floorMod(k,n);int[] b=new int[n];for(int i=0;i<n;i++)b[(i+k)%n]=a[i];System.out.println(Arrays.toString(b));}
    }
}
