import java.util.*;
import java.util.stream.*;

public class RemoveSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.nextLine().replaceAll("\\s+",""));
    }
}
