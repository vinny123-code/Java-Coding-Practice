import java.util.*;
import java.util.stream.*;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double f=sc.nextDouble();System.out.printf(Locale.US,"%.2f%n",(f-32)*5/9);
    }
}
