import java.util.*;
import java.util.stream.*;

public class LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine().trim(),best="";for(String w:s.split("\\s+"))if(w.length()>best.length())best=w;System.out.println(best);
    }
}
