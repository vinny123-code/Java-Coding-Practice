import java.util.*;
import java.util.stream.*;

public class StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();StringBuilder b=new StringBuilder();for(int i=0;i<s.length();){int j=i+1;while(j<s.length()&&s.charAt(i)==s.charAt(j))j++;b.append(s.charAt(i)).append(j-i);i=j;}System.out.println(b);
    }
}
