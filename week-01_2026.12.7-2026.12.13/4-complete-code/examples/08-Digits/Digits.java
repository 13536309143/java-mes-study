public class Digits {
    public static void main(String[] args) {
        int n = 738;
        if (n < 100 || n > 999) return;
        System.out.println(n / 100);
        System.out.println(n / 10 % 10);
        System.out.println(n % 10);
        System.out.println(-10 / 3 + " " + -10 % 3);
    }
}
