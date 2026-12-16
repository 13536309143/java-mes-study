public class Search {
    public static void main(String[] args) {
        int[] a = {7, 2, 7, 7};
        int first = -1, count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 7) continue;
            if (first == -1) first = i;
            count++;
        }
        System.out.println(first + " " + count);
    }
}
