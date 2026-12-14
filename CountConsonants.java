import java.util.*;
import java.util.stream.*;

public class CountConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine().toLowerCase();int c=0;for(char x:s.toCharArray())if(x>='a'&&x<='z'&&"aeiou".indexOf(x)<0)c++;System.out.println(c);
    }
}
