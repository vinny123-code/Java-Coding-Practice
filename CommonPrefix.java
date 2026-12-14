import java.util.*;
import java.util.stream.*;

public class CommonPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();String[]a=new String[n];for(int i=0;i<n;i++)a[i]=sc.next();String p=n==0?"":a[0];for(String x:a)while(!x.startsWith(p))p=p.substring(0,p.length()-1);System.out.println(p);
    }
}
