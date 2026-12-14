import java.util.*;
import java.util.stream.*;

public class IsogramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine().toLowerCase();Set<Character>set=new HashSet<>();boolean ok=true;for(char c:s.toCharArray())if(Character.isLetter(c)&&!set.add(c))ok=false;System.out.println(ok);
    }
}
