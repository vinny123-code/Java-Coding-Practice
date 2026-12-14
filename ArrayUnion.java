import java.util.*;
import java.util.stream.*;

public class ArrayUnion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();Set<Integer>a=new TreeSet<>();for(int i=0;i<n;i++)a.add(sc.nextInt());int m=sc.nextInt();for(int i=0;i<m;i++)a.add(sc.nextInt());System.out.println(a);
    }
}
