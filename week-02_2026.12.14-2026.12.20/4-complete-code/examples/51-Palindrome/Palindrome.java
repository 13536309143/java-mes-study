import java.util.*;

public class Palindrome {
    public static void main(String[] args) {
        String raw = "[level]";
        String s = raw.substring(1, raw.length() - 1);
        System.out.println(s.equals(new StringBuilder(s).reverse().toString()));
        char[] a = s.toCharArray();
        Random random = new Random(7);
        for (int i = a.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        System.out.println(new String(a));
    }
}
