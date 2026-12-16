public class Conversion {
    public static void main(String[] args) {
        short a = 100, b = 200;
        int sum = a + b;
        if (sum >= Short.MIN_VALUE && sum <= Short.MAX_VALUE) {
            short safe = (short) sum;
            System.out.println(safe);
        }
        System.out.println((byte) 130);
        System.out.println((int) (float) 16777217);
        System.out.println((char) ('A' + 1));
    }
}
