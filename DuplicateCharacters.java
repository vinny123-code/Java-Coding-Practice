import java.util.*;
import java.util.stream.*;

public class DuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();Map<Character,Integer>m=new TreeMap<>();for(char c:s.toCharArray())m.merge(c,1,Integer::sum);m.forEach((k,v)->{if(v>1)System.out.print(k+" ");});
    }
}
