import java.util.Random;

public class test1 {
    public static void main(String[] args) {
        Random r = new Random();

        // 1. [0.0, 1.0)
        double num1 = r.nextDouble();
        System.out.println(num1);

        // 2. [0.0, 1.9)  —— 用乘法缩放
        double num2 = r.nextDouble() * 1.9;
        System.out.println(num2);

        // 3. [0.0, 10.0)  —— 用乘法缩放
        double num3 = r.nextDouble(1.5,2.7);
        System.out.println(num3);
    }
}
