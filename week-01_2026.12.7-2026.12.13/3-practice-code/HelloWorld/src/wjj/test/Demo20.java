package wjj.test;

public class Demo20 {
    public static void main(String[] args) {
        // 目标图形：3行，逐行缩进，每行5个星
        //   *****
        //    *****
        //     *****Demo19

        // 1. 外循环：控制图形的行数（共3行）
// 外循环：控制行数（1~9）
        for (int i = 1; i <= 9; i++) {
            // 内循环：控制列数（1~i，形成直角三角形结构）
            for (int j = 1; j <= i; j++) {
                // 打印：被乘数*乘数=积，追加制表符\t对齐
                System.out.print(j + "*" + i + "=" + i * j + "\t");
            }
            // 内层结束，当前行打印完毕，换行
            System.out.println();
        }
    }

}
