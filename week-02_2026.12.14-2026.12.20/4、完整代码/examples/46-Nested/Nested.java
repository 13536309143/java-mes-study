import java.util.*;

public class Nested {
    public static void main(String[] args) {
        Nested outer = new Nested();
        Inner inner = outer.new Inner();
        System.out.println(inner.read());
        System.out.println(new Box().read());
        int base = 4;
        class Local { int result() { return base + 1; } }
        System.out.println(new Local().result());
        var words = new ArrayList<>(List.of("pear","kiwi","apple","banana"));
        Comparator<String> byLength = new Comparator<>() {
            @Override public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length());
            }
        };
        words.sort(byLength);
        System.out.println(words);
        words.sort((a, b) -> Integer.compare(a.length(), b.length()));
        words.sort(Comparator.comparingInt(String::length));
        words.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println(words);
    }

    private int n = 3;
    class Inner { int read() { return n; } }
    static class Box { int read() { return 8; } }
}
