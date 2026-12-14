package wjj.test;

import java.util.Scanner;

public class Demo7 {
    public static void main(String[] args) {
    /*
    键盘录入：

    第一步：找到Scanner这个打工人
    第二步：让Scanner干活

    */
        // 1. 找到Scanner这个打工人
//        Scanner sc = new Scanner(System.in);
//
//        // 2. 让Scanner干活
//        // 接收键盘录入的整数
//        // int num = sc.nextInt();
//        // System.out.println(num);
//        // 接收键盘录入的小数
//        /* double num2 = sc.nextDouble();
//        System.out.println(num2);*/
//        // 接收键盘录入的文本（字符串）
//        String str = sc.next();
//        System.out.println(str);
            /*
    定义两个整数类型的变量num1和num2，键盘录入数据分别为两个变量赋值。
    求两个数的和并进行打印。
    */

        // 1.找到Scanner这个打工人
        Scanner sc = new Scanner(System.in);

        // 2.让Scanner干活
        System.out.println("请键盘录入第一个整数：");
        int num1 = sc.nextInt();
        System.out.println(num1);

        // 3. 让Scanner再次接收第二个整数
        System.out.println("请键盘录入第二个整数：");
        int num2 = sc.nextInt();
        System.out.println(num2);

        // 4.求和
        int result = num1 + num2;
        System.out.println(result);
    }
}
