package study.week01;

// AI 补充：Java 21 中稳定可用的 switch 表达式，不需要预览开关。
public class SwitchExpressionDemo {
    public static void main(String[] args) {
        System.out.println(calculate(10, 20, "+"));
        System.out.println(calculate(10, 3, "/"));
        int month = 12;
        String season = switch (month) {
            case 12, 1, 2 -> "冬季";
            case 3, 4, 5 -> "春季";
            case 6, 7, 8 -> "夏季";
            case 9, 10, 11 -> "秋季";
            default -> throw new IllegalArgumentException("月份必须是 1～12");
        };
        System.out.println(season);
        final int READY = 1;
        switch (1) {
            case READY -> System.out.println("常量变量可以用于 case");
            default -> System.out.println("其他状态");
        }
    }

    public static int calculate(int a, int b, String operator) {
        if (operator == null) {
            throw new IllegalArgumentException("操作符不能为空");
        }
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new IllegalArgumentException("除数不能为 0");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("不支持的操作符");
        };
    }
}
