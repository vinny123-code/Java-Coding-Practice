import java.util.*;
import java.util.stream.*;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),m=sc.nextInt(),p=sc.nextInt();int[][]a=new int[n][m],b=new int[m][p];for(int i=0;i<n;i++)for(int j=0;j<m;j++)a[i][j]=sc.nextInt();for(int i=0;i<m;i++)for(int j=0;j<p;j++)b[i][j]=sc.nextInt();for(int i=0;i<n;i++){for(int j=0;j<p;j++){int s=0;for(int k=0;k<m;k++)s+=a[i][k]*b[k][j];System.out.print(s+" ");}System.out.println();}
    }
}
