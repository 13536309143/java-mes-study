public class Overload {
    public static void main(String[] args) {
        Object x = "Java";
        System.out.println(pick(x));
        System.out.println(pick("Java"));
        System.out.println(pick("Java", 2));
    }

    static String pick(Object x) { return "对象"; }
    static String pick(String x) { return "文本"; }
    static String pick(String x, int n) { return x.repeat(n); }
}
