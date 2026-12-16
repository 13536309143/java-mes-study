import java.util.*;

public class UniqueDraw {
    public static void main(String[] args) {
        Random r = new Random(7);
        System.out.println(Arrays.toString(draw(35, 5, r)));
        System.out.println(Arrays.toString(draw(12, 2, r)));
    }

    static int[] draw(int n, int k, Random r) {
        if (k < 0 || k > n) throw new IllegalArgumentException();
        int[] pool = new int[n];
        for (int i = 0; i < n; i++) pool[i] = i + 1;
        for (int i = 0; i < k; i++) {
            int j = i + r.nextInt(n - i);
            int t = pool[i];
            pool[i] = pool[j];
            pool[j] = t;
        }
        int[] result = Arrays.copyOf(pool, k);
        Arrays.sort(result);
        return result;
    }
}
