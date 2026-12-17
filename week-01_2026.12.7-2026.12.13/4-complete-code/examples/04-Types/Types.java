public class Types {
    public static void main(String[] args) {
        byte level = 127;
        short count = 300;
        int max = Integer.MAX_VALUE;
        long total = 3_000_000_000L;
        float rate = 1.5F;
        double price = 2.75;
        char grade = 'A';
        boolean ok = true;
        System.out.println(level + " " + count + " " + total);
        System.out.println(rate + " " + price + " " + grade + " " + ok);
        System.out.println(max + 1);
        System.out.println((long) max + 1);
    }
}
