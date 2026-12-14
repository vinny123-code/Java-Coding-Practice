import java.util.*;
import java.util.stream.*;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),x=n,s=0; do{int d=x%10,f=1;for(int i=2;i<=d;i++)f*=i;s+=f;x/=10;}while(x>0); System.out.println(s==n);
    }
}
