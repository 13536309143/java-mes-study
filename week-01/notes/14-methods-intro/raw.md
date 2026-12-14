---
id: W01-C16-RAW
title: "方法定义、调用与返回结果：Word 原文摘录"
status: 已有记录
---

# 方法定义、调用与返回结果：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P2029～P2076。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P2029 | Java 方法（函数）
P2030 | public static 返回值类型 方法名(参数1, 参数2...) {
P2031 |     方法体;
P2032 |     return 返回值;
P2033 | }
P2035 | 逐段拆解：
P2036 | public static：修饰符。public 表示公开访问；static 表示静态方法（延续历史 main 方法写法，可直接通过类名调用，无需创建对象）。
P2037 | 返回值类型：方法执行后输出的数据类型（如 int, double, String）；若无返回，必须写 void。
P2038 | 方法名：小驼峰命名（如 getMax, removeDuplicates），见名知意。
P2039 | (参数1, 参数2...)：形参列表，调用时需传入的“原材料”，格式为 数据类型 变量名。
P2040 | 方法体：具体业务逻辑（历史数组遍历、去重、求极值代码均可封装其中）。
P2041 | return 返回值：结束方法并返回结果；若返回类型为 void，可省略 return 或仅写 return;。
P2042 | public static int getSum(int a, int b) {
P2043 |     int sum = a + b;
P2044 | return sum; 
P2045 | }
P2046 | public class Main {
P2047 |     public static void main(String[] args) {
P2048 |         // 调用了getSum方法求两个整数的和
P2049 |         int add = getSum(10, 20);
P2050 |         System.out.println(add);
P2052 |         System.out.println(getSum(10, 20));
P2053 |     }
P2055 |     public static int getSum(int a, int b) {
P2056 |         int sum = a + b;
P2057 |         return sum;
P2058 |     }
P2059 | }
P2062 | public static void main(String[] args) {
P2063 |     // 10 和 20 是【实参】（实际调用时传入的具体数据）
P2064 |     int add = getSum(10, 20); 
P2065 |     System.out.println(getSum(10, 20));
P2066 | }
P2068 | // a 和 b 是【形参】（定义方法时声明的“占位符”，等待接收数据）
P2069 | public static int getSum(int a, int b) { 
P2070 |     int sum = a + b;
P2071 |     return sum;
P2072 | }
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
