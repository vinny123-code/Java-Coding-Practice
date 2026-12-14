import java.util.*;
import java.util.stream.*;

public class LeadersInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[]a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();int mx=Integer.MIN_VALUE;List<Integer>r=new ArrayList<>();for(int i=n-1;i>=0;i--)if(a[i]>=mx){mx=a[i];r.add(mx);}Collections.reverse(r);System.out.println(r);
    }
}
