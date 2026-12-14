import java.util.*;
import java.util.stream.*;

public class DigitSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=Math.abs(sc.nextInt()),s=0; do{s+=n%10;n/=10;}while(n>0); System.out.println(s);
    }
}
