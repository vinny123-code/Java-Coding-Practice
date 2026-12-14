import java.util.*;
import java.util.stream.*;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();int d=sc.nextInt(),c=0;for(char ch:s.toCharArray())if(ch==Character.forDigit(d,10))c++;System.out.println(c);
    }
}
