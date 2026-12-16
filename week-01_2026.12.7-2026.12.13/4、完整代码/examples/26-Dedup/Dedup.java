import java.util.*;

public class Dedup {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3};
        int size = 0;
        for (int read = 0; read < a.length; read++) {
            if (size == 0 || a[read] != a[size - 1]) {
                a[size++] = a[read];
            }
        }
        System.out.println(size + " / " + a.length);
        System.out.println(Arrays.toString(Arrays.copyOf(a, size)));
    }
}
