---
id: W02-C24
title: "大整数与十进制精确计算"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/19-big-numbers/raw.md
---

# 大整数与十进制精确计算

[本周目录](../README.md) · [原稿 P3139～P3214](../../1、自己笔记/19-big-numbers/raw.md) · [课程第 149 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149)

## 本章要解决的问题

为什么 0.1 加 0.2 打印出一长串数字？大整数超过 long 怎么办？

## 核心概念

BigInteger 可表达超出 long 范围的整数。用十进制字符串构造，add、subtract、multiply、divide 分别做加减乘除。divideAndRemainder 一次给出商与余数。pow、max、min 可求整数次幂或比较。它不可变，要接收返回值。

二进制浮点通常不能精确表示 0.1。BigDecimal 适合保留输入的十进制含义，优先直接读字符串。new BigDecimal(0.1) 会把已有 double 的实际值带进来。valueOf(0.1) 使用该 double 的标准字符串表示，无法挽回之前计算已丢失的精度。

除法可能有无限循环小数。10 除以 3 时明确给出小数位数和舍入规则。HALF_UP 在恰好居中时向远离零的方向舍入。比较纯数值用 compareTo，equals 还会检查 scale，也就是小数位尺度。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/ui/FightingGame.java) · [AI 补充完整源码](../../4、完整代码/examples/60-DecimalMath/DecimalMath.java) · [全部例程](../../4、完整代码/README.md)

```java
import java.util.*;
import java.math.*;

public class DecimalMath {
    public static void main(String[] args) {
        BigInteger big = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE);
        System.out.println(big);
        System.out.println(Arrays.toString(big.divideAndRemainder(BigInteger.TEN)));
        System.out.println(0.1 + 0.2);
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");
        System.out.println(a.add(b));
        System.out.println(BigDecimal.TEN.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP));
        BigDecimal x = new BigDecimal("2.0"), y = new BigDecimal("2.00");
        System.out.println(x.compareTo(y) + " " + x.equals(y));
    }
}
```

在当前源码目录运行 `java DecimalMath.java`，Java 21 实测结果如下。

```text
9223372036854775808
[922337203685477580, 8]
0.30000000000000004
0.3
3.33
0 false
```

## 常见误区与纠正

原稿的 0.3 和 3.33 均正确。无舍入参数的精确除法遇到无法有限表示的结果会抛 ArithmeticException。游戏实际使用 int，这一节是独立数值练习。

## 我的理解与未解决问题

原稿见 [P3139 起](../../1、自己笔记/19-big-numbers/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

2.0 和 2.00 怎样比较？

参考答案　compareTo 返回 0，equals 返回 false。若业务只要求数值相等，应比较 compareTo 的结果。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[BigInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigInteger.html) · [BigDecimal](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html)
