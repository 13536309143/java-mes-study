import java.util.*;

public class Median {
    public static void main(String[] args) {
        int[] a = {1, 4}, b = {2, 3};
        int n = a.length + b.length;
        if (n == 0) return;
        int[] c = new int[n];
        int i = 0, j = 0;
        for (int k = 0; k < n; k++) {
            if (j == b.length || (i < a.length && a[i] <= b[j])) c[k] = a[i++];
            else c[k] = b[j++];
        }
        System.out.println(Arrays.toString(c));
        System.out.println(((long) c[(n-1)/2] + c[n/2]) / 2.0);
    }
}
