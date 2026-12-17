public class Logic {
    public static void main(String[] args) {
        int n = 1, d = 0;
        boolean inside = n >= 1 && n <= 10;
        boolean outside = n < 1 || n > 10;
        System.out.println(inside + " " + outside);
        System.out.println(d != 0 && n / d > 1);
        System.out.println(inside ? "区间内" : "区间外");
        System.out.println(!inside ^ outside);
    }
}
