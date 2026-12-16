import java.util.*;

public class Retry {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String text = in.nextLine().strip();
            if (text.equalsIgnoreCase("q")) break;
            try {
                int n = Integer.parseInt(text);
                System.out.println(n > 0 ? "收到 " + n : "需要正数");
            } catch (NumberFormatException e) {
                System.out.println("请重输整数");
            }
        }
    }
}
