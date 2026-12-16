public class ForLoop {
    public static void main(String[] args) {
        int count = 0, sum = 0;
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                count++;
                sum += i;
            }
        }
        System.out.println(count + " " + sum);
        int a = 0, b = 1;
        for (int i = 0; i < 6; i++) {
            System.out.println(a);
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
