import java.util.*;
import java.util.stream.*;

public class AverageArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();double s=0;for(int i=0;i<n;i++)s+=sc.nextDouble();System.out.println(n==0?0:s/n);
    }
}
