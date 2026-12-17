---
id: W01-C07-RAW
title: "Scanner 键盘录入与输入校验：Word 原文摘录"
status: 已有记录
---

# Scanner 键盘录入与输入校验：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P0363～P0496。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P0363 | Scanner
P0366 | package wjj.test;
P0368 | import java.util.Scanner;
P0370 | public class Demo7 {
P0371 |     public static void main(String[] args) {
P0372 |     /*
P0373 |     键盘录入：
P0375 |     第一步：找到Scanner这个打工人
P0376 |     第二步：让Scanner干活
P0378 |     */
P0379 |         // 1. 找到Scanner这个打工人
P0380 |         Scanner sc = new Scanner(System.in);
P0382 |         // 2. 让Scanner干活
P0383 |         // 接收键盘录入的整数
P0384 |         int num = sc.nextInt();
P0385 |         System.out.println(num);
P0386 |         // 接收键盘录入的小数
P0387 |         // 接收键盘录入的文本（字符串）
P0388 |     }
P0389 | }
P0391 | package wjj.test;
P0393 | import java.util.Scanner;
P0395 | public class Demo7 {
P0396 |     public static void main(String[] args) {
P0397 |     /*
P0398 |     键盘录入：
P0400 |     第一步：找到Scanner这个打工人
P0401 |     第二步：让Scanner干活
P0403 |     */
P0404 |         // 1. 找到Scanner这个打工人
P0405 |         Scanner sc = new Scanner(System.in);
P0407 |         // 2. 让Scanner干活
P0408 |         // 接收键盘录入的整数
P0409 |         // int num = sc.nextInt();
P0410 |         // System.out.println(num);
P0411 |         // 接收键盘录入的小数
P0412 |         /* double num2 = sc.nextDouble();
P0413 |         System.out.println(num2);*/
P0414 |         // 接收键盘录入的文本（字符串）
P0415 |         String str = sc.next();
P0416 |         System.out.println(str);
P0417 |     }
P0418 | }
P0420 | package wjj.test;
P0422 | import java.util.Scanner;
P0424 | public class Demo7 {
P0425 |     public static void main(String[] args) {
P0426 |     /*
P0427 |     键盘录入：
P0429 |     第一步：找到Scanner这个打工人
P0430 |     第二步：让Scanner干活
P0432 |     */
P0433 |         // 1. 找到Scanner这个打工人
P0434 | //        Scanner sc = new Scanner(System.in);
P0435 | //
P0436 | //        // 2. 让Scanner干活
P0437 | //        // 接收键盘录入的整数
P0438 | //        // int num = sc.nextInt();
P0439 | //        // System.out.println(num);
P0440 | //        // 接收键盘录入的小数
P0441 | //        /* double num2 = sc.nextDouble();
P0442 | //        System.out.println(num2);*/
P0443 | //        // 接收键盘录入的文本（字符串）
P0444 | //        String str = sc.next();
P0445 | //        System.out.println(str);
P0446 |             /*
P0447 |     定义两个整数类型的变量num1和num2，键盘录入数据分别为两个变量赋值。
P0448 |     求两个数的和并进行打印。
P0449 |     */
P0451 |         // 1.找到Scanner这个打工人
P0452 |         Scanner sc = new Scanner(System.in);
P0454 |         // 2.让Scanner干活
P0455 |         System.out.println("请键盘录入第一个整数：");
P0456 |         int num1 = sc.nextInt();
P0457 |         System.out.println(num1);
P0459 |         // 3. 让Scanner再次接收第二个整数
P0460 |         System.out.println("请键盘录入第二个整数：");
P0461 |         int num2 = sc.nextInt();
P0462 |         System.out.println(num2);
P0464 |         // 4.求和
P0465 |         int result = num1 + num2;
P0466 |         System.out.println(result);
P0467 |     }
P0468 | }
P0471 | package wjj.test;
P0473 | import java.util.Scanner;
P0475 | public class Demo8 {
P0476 |     public static void main(String[] args) {
P0478 |         // BMI = 体重 / 身高的平方
P0480 |         // 1. 键盘录入体重 KG 68.3
P0481 |         Scanner sc = new Scanner(System.in);
P0482 |         System.out.println("请输入您的体重：");
P0483 |         double weight = sc.nextDouble();
P0485 |         // 2. 键盘录入身高 M
P0486 |         System.out.println("请输入您的身高：");
P0487 |         double height = sc.nextDouble();
P0489 |         // 3. 计算BMI
P0490 |         double bmi = weight / (height * height);
P0491 |         System.out.println(bmi);
P0492 |     }
P0493 | }
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
