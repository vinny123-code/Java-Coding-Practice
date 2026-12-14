import java.util.*;
import java.util.stream.*;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();long sum=0;for(int i=0;i<n-1;i++)sum+=sc.nextInt();System.out.println((long)n*(n+1)/2-sum);
    }
}
