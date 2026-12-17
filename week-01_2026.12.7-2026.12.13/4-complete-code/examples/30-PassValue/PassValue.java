public class PassValue {
    public static void main(String[] args) {
        int n = 5;
        int[] a = {5};
        int[] alias = a;
        change(n, a);
        System.out.println(n + " " + a[0]);
        System.out.println(a == alias);
    }

    static void change(int n, int[] data) {
        n = 99;
        data[0] = 8;
        data = new int[]{42};
        System.out.println(n + " " + data[0]);
    }
}
