---
id: W02-C15-RAW
title: "读 API、导包与随机数的范围"
status: 已有记录
---

# 读 API、导包与随机数的范围 · 原文

[12.14.docx](../12.14.docx)　P1995～P2045 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch10)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P1995 | Java 导包（import）规则
P1997 | 情况是否导包举例
P1998 | java.lang 包下的类❌ 不需要（JVM 自动导入）String、System、Math、Integer、Thread、Object
P1999 | 同一个包下的类❌ 不需要自己写的 com.xxx.demo 包里的两个类互相用
P2000 | 其他包（包括 java 的其他子包）✅ 必须导包java.util.Random、java.util.Scanner、java.util.ArrayList、java.sql.Date
P2002 | // 方式1：导包（推荐，最清晰）
P2003 | import java.util.Random;
P2004 | Random r = new Random();
P2006 | // 方式2：全限定名（不导包，直接写完整路径）
P2007 | java.util.Random r = new java.util.Random();
P2009 | // 方式3：通配符导包
P2010 | import java.util.*;   // 导入 util 下所有类
P2011 | Random r = new Random();
P2014 | import java.util.Random;
P2016 | Random r = new Random();
P2017 | r.nextInt();            // 任意 int 范围
P2018 | r.nextInt(10);          // [0, 10)  → 0~9
P2019 | r.nextInt(10) + 1;      // [1, 10]
P2020 | r.nextDouble();         // [0.0, 1.0)
P2021 | r.nextBoolean();        // true / false
P2025 | import java.util.Random;
P2027 | public class test1 {
P2028 |     public static void main(String[] args) {
P2029 |         Random r = new Random();
P2031 |         // 1. [0.0, 1.0)
P2032 |         double num1 = r.nextDouble();
P2033 |         System.out.println(num1);
P2035 |         // 2. [0.0, 1.9)  —— 用乘法缩放
P2036 |         double num2 = r.nextDouble() * 1.9;
P2037 |         System.out.println(num2);
P2039 |         // 3. [0.0, 10.0)  —— 用乘法缩放
P2040 |         double num3 = r.nextDouble(1.5,2.7);
P2041 |         System.out.println(num3);
P2042 |     }
P2043 | }
```
