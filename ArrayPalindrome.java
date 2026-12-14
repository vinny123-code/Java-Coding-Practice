import java.util.*;
import java.util.stream.*;

public class ArrayPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();boolean p=true;for(int i=0;i<n/2;i++)if(a[i]!=a[n-1-i])p=false;System.out.println(p);
    }
}
