---
id: W02-C21
title: "Math、质数与自幂数"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/16-math/raw.md
---

# Math、质数与自幂数

[本周目录](../README.md) · [原稿 P2931～P2997](../../1、自己笔记/16-math/raw.md) · [课程第 146 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146)

## 本章要解决的问题

判断 49 是不是质数，为什么必须试到 7？

## 核心概念

大于 1 的合数可写成两个大于 1 的整数的积。若两个因子都大于平方根，乘积会大于原数，所以只需查到平方根并包含端点。对正整数用 i <= n / i 可以避免 i * i 溢出。

自幂数把每个十进制数位的 k 次幂相加，k 是位数。153 有三位，1 + 125 + 27 = 153。用 % 10 取末位，用 / 10 去掉末位。Math.pow 返回 double，整数练习可用 long 连乘保存精确结果。

Math.max 与 min 可以分别限制下界和上界。ceil 向正无穷取整，floor 向负无穷取整，round 取最近整数且正好一半时取较大的整数。sqrt、cbrt 分别计算平方根和立方根，random 返回 [0,1) 内的值。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/bean/Character.java) · [AI 补充完整源码](../../4、完整代码/examples/57-Numbers/Numbers.java) · [全部例程](../../4、完整代码/README.md)

```java
public class Numbers {
    public static void main(String[] args) {
        System.out.println(prime(49) + " " + prime(97));
        System.out.println(powerSum(153) + " " + powerSum(1634));
        System.out.println(Math.round(-1.5));
        System.out.println(Math.ceil(-1.5) + " " + Math.floor(-1.5));
        System.out.println(Math.sqrt(16) + " " + Math.cbrt(27));
        System.out.println(Math.abs(-10) + " " + Math.pow(2, 3));
    }

    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }
    static boolean powerSum(int n) {
        if (n < 0) return false;
        int k = Integer.toString(n).length(), rest = n;
        long sum = 0;
        do {
            int d = rest % 10;
            long power = 1;
            for (int j = 0; j < k; j++) power *= d;
            sum += power;
            rest /= 10;
        } while (rest > 0);
        return sum == n;
    }
}
```

在当前源码目录运行 `java Numbers.java`，Java 21 实测结果如下。

```text
false true
true true
-1
-1.0 -2.0
4.0 3.0
10 8.0
```

## 常见误区与纠正

P2946 的“四舍五入”要补负数反例。Math.round(-1.5) 为 −1。Math.abs(Integer.MIN_VALUE) 仍然是负数，要先转成 long 再求绝对值。

## 我的理解与未解决问题

原稿见 [P2931 起](../../1、自己笔记/16-math/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

1、2、49、97 哪些是质数？

参考答案　2 和 97。1 不满足定义，2 无需进入循环，49 会在 i 等于 7 时被排除。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[Math](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)
