import java.util.*;

public class Formula {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.ROOT);
        if (!in.hasNextDouble()) return;
        double w = in.nextDouble();
        if (!in.hasNextDouble()) return;
        double h = in.nextDouble();
        if (!Double.isFinite(w) || !Double.isFinite(h) || w <= 0 || h <= 0) {
            System.out.println("无效输入");
            return;
        }
        double value = w / (h * h);
        if (Double.isFinite(value) && value > 0) System.out.printf(Locale.ROOT, "%.2f%n", value);
        else System.out.println("超出范围");
    }
}
