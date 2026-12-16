import java.util.*;

public class LastWord {
    public static void main(String[] args) {
        System.out.println(length("Hello Java  "));
        System.out.println(length("  "));
        System.out.println("abc".toUpperCase(Locale.ROOT));
    }

    static int length(String s) {
        int i = s.length() - 1;
        while (i >= 0 && Character.isWhitespace(s.charAt(i))) i--;
        int end = i;
        while (i >= 0 && !Character.isWhitespace(s.charAt(i))) i--;
        return end - i;
    }
}
