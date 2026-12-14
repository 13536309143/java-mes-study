package wjj.test;

public class Demo19 {
    public static void main(String[] args) {
        // 目标图形：3行，逐行缩进，每行5个星
        //   *****
        //    *****
        //     *****Demo19

        // 1. 外循环：控制图形的行数（共3行）
        for (int i = 1; i <= 3; i++) {

            // 2. 内循环1：控制每一行打印多少个空格（形成缩进）
            // i=1打1个空格，i=2打2个，i=3打3个
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }

            // 3. 内循环2：控制每一行打印多少个星号（固定5个）
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }

            // 4. 每行结束换行
            System.out.println();
        }
    }

}
