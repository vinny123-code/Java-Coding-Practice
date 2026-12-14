import java.util.*;
import java.util.stream.*;

public class ReverseWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine().trim();if(!s.isEmpty()){String[]a=s.split("\\s+");Collections.reverse(Arrays.asList(a));System.out.println(String.join(" ",a));}
    }
}
