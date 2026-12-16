public class Numbers {
    public static void main(String[] args) {
        System.out.println(prime(49) + " " + prime(97));
        System.out.println(powerSum(153) + " " + powerSum(1634));
        System.out.println(Math.round(-1.5));
        System.out.println(Math.ceil(-1.5) + " " + Math.floor(-1.5));
        System.out.println(Math.sqrt(16) + " " + Math.cbrt(27));
        System.out.println(Math.abs(-10) + " " + Math.pow(2, 3));
    }

    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }
    static boolean powerSum(int n) {
        if (n < 0) return false;
        int k = Integer.toString(n).length(), rest = n;
        long sum = 0;
        do {
            int d = rest % 10;
            long power = 1;
            for (int j = 0; j < k; j++) power *= d;
            sum += power;
            rest /= 10;
        } while (rest > 0);
        return sum == n;
    }
}
