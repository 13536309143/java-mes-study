---
id: W01-C10-RAW
title: "字符串拼接、赋值、比较与逻辑运算：Word 原文摘录"
status: 已有记录
---

# 字符串拼接、赋值、比较与逻辑运算：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P0702～P0959。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P0702 | 字符串运算
P0703 | 字符串只有 + 操作，没有其他操作
P0704 | 任意数据 + 字符串都是拼接操作，并产生一个新的字符串
P0705 | 代码示例（Variable.java）
P0706 | 表达式
P0708 | 结果
P0711 | 123 + "aaa"="123aaa"
P0712 | 10 + 8 + "岁"="18岁"
P0713 | 注：10 + 8 + "岁" 体现了从左到右的运算逻辑，先算 10 + 8 得 18，再与字符串 "岁" 拼接为 "18岁"。
P0714 | 10 + 8 + "岁" + 1 + 2="18岁12"
P0715 | 注：延续上轮字符串拼接逻辑，运算从左到右执行：先算 10 + 8 得 18，拼接 "岁" 得 "18岁"，随后 1 和 2 遇字符串转为拼接（非加法），最终结果为 "18岁12"（若需得 "18岁3" 需加括号：10 + 8 + "岁" + (1 + 2)）。
P0718 | // 字符串拼接的形式打印数据
P0719 | // 2小时42分30秒
P0720 | System.out.println(hours + "小时" + min + "分" + second + "秒");
P0722 | 自增自减运算符
P0724 | 符号 说明
P0725 | ++ 变量的值 + 1
P0727 | -- 变量的值 - 1
P0728 | 代码示例（Variable.java）
P0729 | int a = 10;
P0730 | a++;  // 等同于 a = a + 1;
P0731 | System.out.println(a); // 11
P0733 | 赋值运算符
P0734 | 符号说明举例
P0735 | =直接赋值int a=10，将10赋值给a
P0736 | +=加后赋值a+=b，将a+b的值给a
P0737 | -=减后赋值a-=b，将a-b的值给a
P0738 | *=乘后赋值a*=b，将a×b的值给a
P0739 | /=除后赋值a/=b，将a÷b的商给a
P0740 | %=取余赋值a%=b，将a÷b的余数给a
P0744 | 关系运算符（比较运算符）
P0746 | 符号说明（以变量 a、b 为例）结果
P0747 | ==判断a是否等于b成立（true）
P0748 | !=判断a是否不等于b不成立（false）
P0749 | >判断a是否大于b成立（true）
P0750 | >=判断a是否大于等于b不成立（false）
P0751 | <判断a是否小于b成立（true）
P0752 | <=判断a是否小于等于b不成立（false）
P0755 | package wjj.test;
P0757 | import java.util.Scanner;
P0759 | public class Demo14 {
P0760 |     public static void main(String[] args) {
P0761 |     /*
P0762 |     练习1：键盘录入你和你好基友的身高，比一比谁更高？
P0763 |     练习2：键盘录入一个3位数，判断是否能被3整除
P0764 |     */
P0766 |         // 1. 键盘录入两个小数，分别表示我和好基友的身高
P0767 |         Scanner sc = new Scanner(System.in);
P0768 |         System.out.println("请输入我的身高：");
P0769 |         double myHeight = sc.nextDouble();
P0770 |         System.out.println("请输入我好基友的身高：");
P0771 |         double friendHeight = sc.nextDouble();
P0773 |         // 2. 比较
P0774 |         boolean result = myHeight >= friendHeight;
P0775 |         System.out.println(result);
P0776 |     }
P0777 | }
P0780 | public static void main(String[] args) {
P0781 |     // 练习2：键盘录入一个3位数，判断是否能被3整除
P0783 |     // 1. 键盘录入一个三位数
P0784 |     Scanner sc = new Scanner(System.in);
P0785 |     System.out.println("请输入一个3位数：");
P0786 |     int number = sc.nextInt();
P0788 |     // 2. 拆分
P0789 |     int ge = number % 10;
P0790 |     int shi = number / 10 % 10;
P0791 |     int bai = number / 100;
P0793 |     // 3. 求和
P0794 |     int sum = ge + shi + bai;
P0796 |     // 4. 判断是否能被3整除
P0797 |     boolean result = sum % 3 == 0;
P0798 |     System.out.println(result);
P0799 | }
P0801 | 逻辑运算符
P0802 | 符号作用说明
P0803 | &与（而且）​同时成立才是符合要求的（全真则真，有假则假）
P0804 | |或（或者）​只要有一个符合要求即可（有真则真，全假则假）
P0805 | !非（取反）​取反（真变假，假变真）
P0809 | package wjj.test;
P0811 | import java.util.Scanner;
P0813 | public class Demo15 {
P0814 |     public static void main(String[] args) {
P0815 |     /*
P0816 |     练习1：键盘录入一个整数，判断这个数字是否在1~10之间
P0817 |     练习2：键盘录入一个整数，判断这个数字是否不在1~10之间
P0818 |     */
P0820 |         // 1. 键盘录入一个整数
P0821 |         Scanner sc = new Scanner(System.in);
P0822 |         System.out.println("请输入一个整数：");
P0823 |         int number = sc.nextInt();
P0825 |         // 2. 判断这个数字是否在1~10之间
P0826 |         // number > 1 且 number < 10 同时满足 &
P0827 |         boolean result1 = number > 1 & number < 10;
P0828 |         System.out.println(result1);
P0829 |     }
P0830 | }
P0833 | public static void main(String[] args) {
P0834 |     // 练习2：键盘录入一个整数，判断这个数字是否不在1~10之间
P0836 |     // 1. 键盘录入一个整数
P0837 |     Scanner sc = new Scanner(System.in);
P0838 |     System.out.println("请输入一个整数：");
P0839 |     int number = sc.nextInt();
P0841 |     // 2. 判断这个数字是否不在1~10之间
P0842 |     boolean result = number <= 1 | number >= 10;
P0843 |     System.out.println(result);
P0844 | }
P0847 | 短路逻辑运算符
P0848 | 符号作用案例说明
P0849 | &&短路与​a > 1 && a < 10左边为 false，右边不执行（全真则真，有假则假）
P0850 | ||短路或​a < 1 || a > 10左边为 true，右边不执行（有真则真，全假则假）
P0854 | int a = 5;
P0855 | // 短路与：左边 a < 3 为 false，右边 a++ 不执行
P0856 | boolean res1 = (a < 3) && (++a > 0);
P0857 | System.out.println(res1); // false
P0858 | System.out.println(a);    // 输出 5（右边没执行，a没自增）
P0860 | int b = 5;
P0861 | // 短路或：左边 b > 3 为 true，右边 b++ 不执行
P0862 | boolean res2 = (b > 3) || (++b > 0);
P0863 | System.out.println(res2); // true
P0864 | System.out.println(b);    // 输出 5（右边没执行，b没自增）
P0866 | public static void main(String[] args) {
P0867 |     /*
P0868 |     需求1：
P0869 |     键盘录入一个四位整数，判断这个数字是否为回文数。
P0870 |     需求2：
P0871 |     寻找7的有缘数，定义一个两位整数，只要该数字包含7或者是7的倍数，就是7的有缘数
P0872 |     */
P0874 |     // 键盘录入一个四位整数
P0875 |     // 1. 键盘录入一个四位整数
P0876 |     Scanner sc = new Scanner(System.in);
P0877 |     System.out.println("请输入一个四位整数：");
P0878 |     int number = sc.nextInt();
P0880 |     // 2. 数字拆分
P0881 |     int ge = number % 10;
P0882 |     int shi = number / 10 % 10;
P0883 |     int bai = number / 100 % 10;
P0884 |     int qian = number / 1000 % 10;
P0886 |     System.out.println(ge);
P0887 |     System.out.println(shi);
P0888 |     System.out.println(bai);
P0889 |     System.out.println(qian);
P0891 |     // 3. 判断是否为回文数
P0892 |     // qian == ge && bai == shi
P0893 |     System.out.println(qian == ge && bai == shi);
P0894 | }
P0896 | public static void main(String[] args) {
P0897 |     // 寻找7的有缘数，定义一个两位整数，只要该数字包含7或者是7的倍数，就是7的有缘数
P0899 |     // 1. 定义一个两位整数
P0900 |     int number = 71;
P0902 |     // 包含7：个位或者十位是7即可
P0903 |     // 7的倍数：number % 7 == 0
P0905 |     // 2. 获取个位、十位
P0906 |     int ge = number % 10;
P0907 |     int shi = number / 10;
P0909 |     // 3. 判断当前数字是否是7的有缘数
P0910 |     // ge == 7 || shi == 7 || number % 7 == 0
P0911 |     System.out.println(ge == 7 || shi == 7 || number % 7 == 0);
P0912 | }
P0914 | 三元运算符
P0915 | 关系表达式 ? 表达式1 : 表达式2;
P0916 | 2. 计算规则
P0917 | 先计算关系表达式的值（结果为 boolean 类型）。
P0918 | 成立（true）：整体返回 表达式1​ 的值。
P0919 | 不成立（false）：整体返回 表达式2​ 的值。
P0920 | 3. 本质
P0921 | 三元运算符（也称三目运算符）是 if-else 分支结构的简化写法，常用于根据条件二选一赋值。
P0922 | public static void main(String[] args) {
P0923 |     // 利用三元运算符，求两个整数的较大值
P0925 |     // 1. 定义两个变量，记录整数
P0926 |     int a = 10;
P0927 |     int b = 20;
P0929 |     // 2. 利用三元运算符，求两个整数的较大值
P0930 |     // 格式：关系表达式 ? 表达式1 : 表达式2;
P0931 |     int max = a > b ? a : b;
P0932 |     System.out.println(max);
P0934 |     // 也可直接打印（图中底部高亮行）
P0935 |     System.out.println(a > b ? a : b);
P0936 | }
P0940 | Java运算符优先级表解析
P0941 | 优先级层级运算符类别具体运算符结合性历史代码串联示例
P0942 | 1（最高）括号/成员/数组()、[]、.左→右(a > b) 强制优先；number / 10 % 10 拆分数字
P0943 | 2单目/自增自减!、+（正）、-（负）、++、--右→左​!flag；i++
P0944 | 3算术乘除取余*、/、%左→右number % 7 == 0（先算取余）
P0945 | 4算术加减+、-左→右a + b
P0946 | 5移位（了解）<<、>>、>>>左→右-
P0947 | 6关系（大小）<、<=、>、>=左→右a > 1 && a < 10（先比大小）
P0948 | 7关系（相等）==、!=左→右ge == 7、qian == ge
P0949 | 8~10位运算（了解）&、^、|左→右基础逻辑中较少用
P0950 | 11逻辑与（短路）&&左→右qian==ge && bai==shi（回文数）
P0951 | 12逻辑或（短路）||左→右ge==7 || shi==7 || number%7==0（有缘数）
P0952 | 13三元运算符? :右→左​a > b ? a : b（求较大值）
P0953 | 14（最低）赋值/复合赋值=、+=、-=、%=等右→左​int max = a > b ? a : b;
P0955 | 整体顺序：算术 → 关系 → 逻辑 → 三元 → 赋值
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
