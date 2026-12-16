import java.util.*;

public class DeleteValue {
    public static void main(String[] args) {
        int[] a = {2, 3, 2, 2, 4};
        int size = 0;
        for (int read = 0; read < a.length; read++) {
            if (a[read] != 2) a[size++] = a[read];
        }
        System.out.println(Arrays.toString(Arrays.copyOf(a, size)));
    }
}
