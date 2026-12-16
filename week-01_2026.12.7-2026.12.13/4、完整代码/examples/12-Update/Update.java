public class Update {
    public static void main(String[] args) {
        int x = 3;
        int before = x++;
        int after = ++x;
        System.out.println(before + " " + after + " " + x);
        System.out.println(x--);
        System.out.println(--x);
        byte b = 127;
        b += 1;
        System.out.println(b);
    }
}
