---
id: W02-C23
title: "包装类、拆箱与字符串解析"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/18-wrappers/raw.md
---

# 包装类、拆箱与字符串解析

[本周目录](../README.md) · [原稿 P3068～P3138](../../1、自己笔记/18-wrappers/raw.md) · [课程第 148 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148)

## 本章要解决的问题

输入框给出的是字符串，怎样得到一个可以计算的整数？

## 核心概念

八组对应关系为 byte 与 Byte、short 与 Short、int 与 Integer、long 与 Long、float 与 Float、double 与 Double、char 与 Character、boolean 与 Boolean。集合的类型参数需要引用类型，所以用 ArrayList<Integer>。

把 int 赋给 Integer 会装箱，反过来会拆箱。Integer.parseInt("123") 返回 int，Integer.valueOf("123") 返回 Integer。Double.parseDouble 和 Long.parseLong 可解析其他数值。项目先 trim，空串走默认值，再转换并检查剩余点数。

对两个 Integer 用 == 比较的是身份。在规定范围内对某些常量装箱有身份保证，超出范围不能依赖结果。比较可空包装对象可用 Objects.equals。和 int 混合比较时留意自动拆箱。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/ui/FightingGame.java) · [AI 补充完整源码](../../4、完整代码/examples/59-Boxing/Boxing.java) · [全部例程](../../4、完整代码/README.md)

```java
import java.util.*;

public class Boxing {
    public static void main(String[] args) {
        Integer a = 128, b = 128;
        System.out.println(Objects.equals(a, b));
        System.out.println(Integer.parseInt("123") + 1);
        List<Integer> list = new ArrayList<>();
        list.add(20);
        int n = list.get(0);
        System.out.println(n);
        try {
            System.out.println(Integer.parseInt("2147483648"));
        } catch (NumberFormatException ex) {
            System.out.println("超出 int 范围");
        }
    }
}
```

在当前源码目录运行 `java Boxing.java`，Java 21 实测结果如下。

```text
true
124
20
超出 int 范围
```

## 常见误区与纠正

P3135 应写 a.equals(b) 或 Objects.equals(a,b)。强行拆箱 null 会抛 NullPointerException。超出 int 范围的十进制文本会抛 NumberFormatException，不能靠范围判断替代解析失败处理。

## 我的理解与未解决问题

原稿见 [P3068 起](../../1、自己笔记/18-wrappers/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

字符串 "020" 解析后是多少？能用它保存编号吗？

参考答案　parseInt 默认十进制，结果为 20。若前导零有含义，应把编号保留为字符串。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)
