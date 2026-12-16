import java.util.*;

public class Range {
    public static void main(String[] args) {
        Random r = new Random(7);
        double x = r.nextDouble(1.5, 2.7);
        System.out.println(x >= 1.5 && x < 2.7);
        StringBuilder b = new StringBuilder("ABCD");
        b.insert(r.nextInt(b.length() + 1), r.nextInt(10));
        System.out.println(b);
    }
}
