---
id: W01-C19-RAW
title: "形参、实参、return 与数组打印方法：Word 原文摘录"
status: 已有记录
---

# 形参、实参、return 与数组打印方法：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P2182～P2220。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P2182 | 形参（形式参数）：
P2183 | 定义在方法声明括号里的参数（如 int a, int b）。它只在方法被调用时才分配内存，相当于一个“空盒子”，用来规定方法需要什么类型、几个数据。
P2184 | 实参（实际参数）：
P2185 | 在方法被调用时，真正传给方法的数据（如 10, 20，或变量 add）。它必须是具体的值或已赋值的变量，用来把数据装进“空盒子”。
P2187 | return:结束方法，将结果返回给调用处
P2189 | 1.什么是方法?
P2190 | 程序中的独立功能，也是最小的执行单元
P2191 | 2.方法的使用场景?把程序中经常使用的独立功能打包起来，放在方法当中
P2192 | 3.方法的好处?
P2193 | 提高代码的复用性/可维护性
P2195 | import org.jetbrains.annotations.NotNull;
P2197 | public class MethodDemo {
P2198 |     public static void main(String[] args) {
P2199 |         // 1. 定义数组
P2200 |         int[] arr = {1, 2, 3, 4, 5};
P2202 |         // 2. 调用方法遍历数组
P2203 |         printArr(arr);
P2204 |     }
P2206 |     // 定义方法遍历数组
P2207 |     // 没有返回值的，不需要把结果返回给上面的调用处，此处返回值类型void
P2208 |     public static void printArr(@NotNull int[] arr) {
P2209 |         System.out.print("[");
P2210 |         for (int i = 0; i < arr.length; i++) {
P2211 |             if (i == arr.length - 1) {
P2212 |                 System.out.print(arr[i]);
P2213 |             } else {
P2214 |                 System.out.print(arr[i] + ", ");
P2215 |             }
P2216 |         }
P2217 |         System.out.println("]");
P2218 |     }
P2219 | }
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
