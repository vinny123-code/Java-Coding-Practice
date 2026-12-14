import java.util.*;
import java.util.stream.*;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c=sc.nextDouble();System.out.printf(Locale.US,"%.2f%n",c*9/5+32);
    }
}
