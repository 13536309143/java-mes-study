package study.week01;

// AI 补充：用最小输出核对类型、整数除法和运算符规则。
public class NumericRulesDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        System.out.println("integer division = " + a / b);
        System.out.println("cast before division = " + (double) a / b);
        System.out.println("cast after division = " + (double) (a / b));
        System.out.println("negative remainder = " + (-10 % 3));
        System.out.println("narrow 300 to byte = " + (byte) 300);
        long exact = 16_777_217L;
        float approximate = exact;
        System.out.println("widening may lose precision = " + (long) approximate);
        System.out.println("ASCII B to lower case = " + (char) ('B' + 32));
        System.out.println("concat = " + (10 + 8 + "岁" + 1 + 2));
        int counter = 0;
        boolean result = false && ++counter > 0;
        System.out.println("short circuit = " + result + ", counter = " + counter);
        System.out.println("inclusive boundaries = " + inRange(1) + ", " + inRange(10));
        System.out.println("floating zero = " + (1.0 / 0.0));
    }

    private static boolean inRange(int number) {
        return number >= 1 && number <= 10;
    }
}
