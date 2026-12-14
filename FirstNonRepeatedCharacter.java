import java.util.*;
import java.util.stream.*;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();Map<Character,Integer>m=new LinkedHashMap<>();for(char c:s.toCharArray())m.merge(c,1,Integer::sum);Character r=null;for(char c:s.toCharArray())if(m.get(c)==1){r=c;break;}System.out.println(r==null?"NONE":r);
    }
}
