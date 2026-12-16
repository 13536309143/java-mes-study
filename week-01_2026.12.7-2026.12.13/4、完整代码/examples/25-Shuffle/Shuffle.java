import java.util.*;

public class Shuffle {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        Random r = new Random(7);
        for (int i = a.length - 1; i > 0; i--) {
            int j = r.nextInt(i + 1);
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
    }
}
