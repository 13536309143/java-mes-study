---
id: W01-C08-RAW
title: "算术运算、数位拆分与时间换算：Word 原文摘录"
status: 已有记录
---

# 算术运算、数位拆分与时间换算：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P0497～P0610。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P0497 | package wjj.test;
P0499 | public class Demo9 {
P0500 |     public static void main(String[] args) {
P0502 |     /*
P0503 |         算数运算符：+ - * / %
P0505 |         整数计算、小数计算
P0506 |     */
P0508 |     // 1. 整数计算
P0509 |     // 细节：整数相除结果还是整数，就是商
P0510 |     //      其他运算跟数学中是一模一样的
P0511 |     int a = 10;
P0512 |     int b = 3;
P0514 |     System.out.println(a + b); // 13
P0515 |     System.out.println(a - b); // 7
P0516 |     System.out.println(a * b); // 30
P0517 |     System.out.println(a / b); // 3
P0518 |     System.out.println(a % b); // 1
P0520 |     System.out.println("--------------------");
P0522 |     // 2. 小数计算
P0523 |     // 细节：小数直接参与计算，结果有可能不精确
P0524 |     double c = 10.0;
P0525 |     double d = 3.0;
P0527 |     System.out.println(c + d); // 13.0
P0528 |     System.out.println(c - d); // 7.0
P0529 |     System.out.println(c * d); // 30.0
P0530 |     System.out.println(c / d); // 3.3333333333333335
P0531 |     System.out.println(c % d); // 1.0
P0532 |     }
P0533 | }
P0535 | "C:\Program Files\Java\jdk-21\bin\java.exe" "-javaagent:E:\Program Files\JetBrains\IntelliJ IDEA 2026.3.1\plugins\java\lib\idea_rt.jar=65522" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath E:\java-mes-study\notes\week-01\HelloWorld\out\production\HelloWorld wjj.test.Demo9
P0536 | 13
P0537 | 7
P0538 | 30
P0539 | 3
P0540 | 1
P0541 | --------------------
P0542 | 13.0
P0543 | 7.0
P0544 | 30.0
P0545 | 3.3333333333333335
P0546 | 1.0
P0549 | package wjj.test;
P0551 | import java.util.Scanner;
P0553 | public class Demo10 {
P0554 |     public static void main(String[] args) {
P0556 |     /*
P0557 |         需求：键盘录入一个三位数，将其拆分为个位、十位、百位后，打印在控制台
P0558 |     */
P0559 |         // 1. 键盘录入一个三位数
P0560 |         // 如果是AI自动生成的下面代码，需要点击Scanner. alt + 回车（修改错误），选择第一个import即可
P0561 |         Scanner sc = new Scanner(System.in);
P0562 |         // alt + p ：强制让AI自动生成代码
P0563 |         System.out.println("请输入一个三位数");
P0564 |         int number = sc.nextInt();
P0565 |         System.out.println(number);
P0567 |         // 2. 拆分
P0568 |         // 个位
P0569 |         int ge = number % 10;
P0570 |         System.out.println(ge);
P0572 |         // 十位
P0573 |         int shi = number / 10 % 10;
P0574 |         System.out.println(shi);
P0576 |         // 百位
P0577 |         // 123 / 100 = 1
P0578 |         // 1 % 100 = 0 ... 1
P0579 |         int bai = number / 100 % 10;
P0580 |         System.out.println(bai);
P0581 |     }
P0582 | }
P0584 | 
[原文此处含图片：image6.png]
P0586 | package wjj.test;
P0588 | public class Demo11 {
P0589 |     public static void main(String[] args) {
P0591 |         // 1. 定义变量记录秒数
P0592 |         int seconds = 3661;
P0594 |         // 2. 获取小时数
P0595 |         int hours = seconds / 3600; //3661 / 3600 = 1 .... 61
P0596 |         System.out.println(hours);
P0598 |         // 3. 获取分钟数
P0599 |         // 总秒数 3661 - 小时数 3600 = 61
P0600 |         // 61 / 60 = 1分钟 ... 1秒钟
P0601 |         // 3661 % 3600 = 1 ... 61
P0602 |         // 7220 % 3600 = 2 ... 20
P0603 |         int min = seconds % 3600 / 60;
P0604 |         System.out.println(min);
P0606 |         // 4. 获取秒数
P0607 |         int second = seconds % 3600 % 60;
P0608 |         System.out.println(second);
P0609 |     }
P0610 | }
```

## 原文插图

P0584：

![原文插图 image6.png](../source-assets/image6.png)


## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
