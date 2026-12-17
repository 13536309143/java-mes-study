public class Maximum {
    public static void main(String[] args) {
        int[] a = {-7, -2, -9, -2};
        if (a.length == 0) return;
        int best = 0, min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[best]) best = i;
            if (a[i] < min) min = a[i];
        }
        System.out.println(a[best] + " " + best + " " + min);
    }
}
