package wjj.test;

import java.util.Scanner;

public class Demo21 {
    public static void main(String[] args) {
        /* 需求：键盘录入5个整数，存入数组并遍历 */

        // 1. 动态初始化：长度5，元素默认全为 0
        int[] arr = new int[5];

        // 2. 键盘录入 + 边录边存
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入一个整数:");
            int num = sc.nextInt(); // 接收输入
             arr[i] = num; // 原注释：把数据赋值给数组（覆盖默认值0）
        }

        // 3. 遍历输出（获取元素）
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
