import java.util.*;
import java.util.stream.*;

public class ArrayFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();Map<Integer,Integer>m=new LinkedHashMap<>();for(int i=0;i<n;i++)m.merge(sc.nextInt(),1,Integer::sum);System.out.println(m);
    }
}
