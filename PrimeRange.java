import java.util.*;
import java.util.stream.*;

public class PrimeRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(); for(int n=Math.max(2,a);n<=b;n++){boolean p=true;for(int d=2;d<=n/d;d++)if(n%d==0){p=false;break;}if(p)System.out.print(n+" ");}
    }
}
