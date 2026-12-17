public class WhileLoop {
    public static void main(String[] args) {
        long n = 6;
        if (n <= 0) return;
        int steps = 0;
        while (n != 1 && steps < 100) {
            if (n % 2 != 0 && n > (Long.MAX_VALUE - 1) / 3) break;
            n = n % 2 == 0 ? n / 2 : 3 * n + 1;
            steps++;
            System.out.println(n);
        }
        System.out.println("步数 " + steps);
    }
}
