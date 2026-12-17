package study.week01;

import java.util.Scanner;

// AI 补充：读取正整数；非法行被消耗，输入结束时正常退出。
public class InputValidationDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入晶圆数量（正整数；q 退出）：");
            if (!scanner.hasNextLine()) {
                System.out.println("输入结束");
                break;
            }
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("已退出");
                break;
            }
            int count;
            try {
                count = Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("请输入 int 范围内的整数");
                continue;
            }
            if (count <= 0) {
                System.out.println("晶圆数量必须大于 0");
                continue;
            }
            System.out.println("有效数量：" + count);
        }
        // 这里只在整个独立程序结束时关闭；工具方法不应关闭共享的 System.in。
        scanner.close();
    }
}
