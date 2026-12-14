import java.util.*;
import java.util.stream.*;

public class PairSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();int[] a=new int[n];for(int i=0;i<n;i++)a[i]=sc.nextInt();int t=sc.nextInt();Set<Integer>s=new HashSet<>();boolean f=false;for(int x:a){if(s.contains(t-x)){f=true;break;}s.add(x);}System.out.println(f);
    }
}
