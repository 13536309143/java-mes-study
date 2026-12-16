public class Methods {
    public static void main(String[] args) {
        long total = add(7, 8);
        show(total * 2);
    }

    static long add(int a, int b) {
        return (long) a + b;
    }
    static void show(long value) {
        System.out.println("合计 " + value);
    }
}
