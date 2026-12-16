public class PrintArray {
    public static void main(String[] args) {
        int[] a = {4, 8, 9};
        System.out.println(format(a, 2));
        System.out.println(format(a, 9));
        System.out.println(format(null, 1));
    }

    static String format(int[] a, int n) {
        if (a == null) return "无数组";
        int end = Math.min(a.length, Math.max(0, n));
        String text = "[";
        for (int i = 0; i < end; i++) {
            if (i > 0) text += ", ";
            text += a[i];
        }
        return text + "]";
    }
}
