package wjj.test;

public class Demo11 {
    public static void main(String[] args) {

        // 1. 定义变量记录秒数
        int seconds = 3661;

        // 2. 获取小时数
        int hours = seconds / 3600; //3661 / 3600 = 1 .... 61
        System.out.println(hours);

        // 3. 获取分钟数
        // 总秒数 3661 - 小时数 3600 = 61
        // 61 / 60 = 1分钟 ... 1秒钟
        // 3661 % 3600 = 1 ... 61
        // 7220 % 3600 = 2 ... 20
        int min = seconds % 3600 / 60;
        System.out.println(min);

        // 4. 获取秒数
        int second = seconds % 3600 % 60;
        System.out.println(second);
    }
}
