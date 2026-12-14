import java.util.*;
import java.util.stream.*;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();Map<Character,Integer>m=new LinkedHashMap<>();for(char c:s.toCharArray())m.merge(c,1,Integer::sum);System.out.println(m);
    }
}
