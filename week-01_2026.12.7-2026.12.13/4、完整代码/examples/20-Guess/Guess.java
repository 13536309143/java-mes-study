import java.util.*;

public class Guess {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int target = 7;
        for (int i = 1; i <= 3 && in.hasNextInt(); i++) {
            int x = in.nextInt();
            if (x == target) {
                System.out.println("猜中 " + i);
                return;
            }
            System.out.println(x < target ? "小了" : "大了");
        }
        System.out.println("结束");
    }
}
