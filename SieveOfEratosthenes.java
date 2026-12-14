import java.util.*;
import java.util.stream.*;

public class SieveOfEratosthenes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(); boolean[] p=new boolean[n+1]; Arrays.fill(p,true); if(n>=0)p[0]=false;if(n>=1)p[1]=false; for(int i=2;i<=n/i;i++)if(p[i])for(int j=i*i;j<=n;j+=i)p[j]=false; for(int i=2;i<=n;i++)if(p[i])System.out.print(i+" ");
    }
}
