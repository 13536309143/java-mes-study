public class Water {
    public static void main(String[] args) {
        int[] h = {3, 0, 2, 0, 4};
        int[] left = new int[h.length];
        int high = 0;
        for (int i = 0; i < h.length; i++) {
            high = Math.max(high, h[i]);
            left[i] = high;
        }
        int right = 0;
        long total = 0;
        for (int i = h.length - 1; i >= 0; i--) {
            right = Math.max(right, h[i]);
            total += Math.min(left[i], right) - h[i];
        }
        System.out.println(total);
    }
}
