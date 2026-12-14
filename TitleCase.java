import java.util.*;
import java.util.stream.*;

public class TitleCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine().toLowerCase();StringBuilder b=new StringBuilder();boolean start=true;for(char c:s.toCharArray()){b.append(start?Character.toUpperCase(c):c);start=Character.isWhitespace(c);}System.out.println(b);
    }
}
