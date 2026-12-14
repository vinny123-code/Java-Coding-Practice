import java.util.*;
import java.util.stream.*;

public class MatrixDiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),s=0;for(int i=0;i<n;i++)for(int j=0;j<n;j++){int x=sc.nextInt();if(i==j||i+j==n-1)s+=x;}System.out.println(s);
    }
}
