---
id: W02-C14
title: "嵌套类、匿名内部类与 Lambda"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/09-nested-classes/raw.md
---

# 嵌套类、匿名内部类与 Lambda

[本周目录](../README.md) · [原稿 P1764～P1994](../../1、自己笔记/09-nested-classes/raw.md) · [课程第 121–124 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=121)

## 本章要解决的问题

把一条排序规则交给集合，为什么能有几种不同写法？

## 核心概念

非静态成员内部类关联外部实例，用 outer.new Inner() 创建。静态嵌套类用 new Outer.Nested()，不需要外部实例。局部类定义在方法等局部作用域内。匿名类在 new 表达式中声明并创建，可继承类或实现接口。

局部类、匿名类与 Lambda 捕获局部变量时，变量必须是 final 或事实上不再赋值。捕获的引用指向可变列表时，仍能修改列表内容。匿名类不能显式声明构造器，编译器会隐式声明一个。需要初始化时能用实例初始化块。

Lambda 的目标类型须为函数式接口。匿名类中的 this 指向该匿名对象，Lambda 沿用外层作用域的 this。匿名比较器与 Lambda 都可按长度排序。Comparator.comparingInt(String::length) 用方法引用提取长度。

## 示例与实践

[原始练习](../../3、练习代码/learn/src/AnonInnerClassTest.java) · [AI 补充完整源码](../../4、完整代码/examples/46-Nested/Nested.java) · [全部例程](../../4、完整代码/README.md)

```java
import java.util.*;

public class Nested {
    public static void main(String[] args) {
        Nested outer = new Nested();
        Inner inner = outer.new Inner();
        System.out.println(inner.read());
        System.out.println(new Box().read());
        int base = 4;
        class Local { int result() { return base + 1; } }
        System.out.println(new Local().result());
        var words = new ArrayList<>(List.of("pear","kiwi","apple","banana"));
        Comparator<String> byLength = new Comparator<>() {
            @Override public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length());
            }
        };
        words.sort(byLength);
        System.out.println(words);
        words.sort((a, b) -> Integer.compare(a.length(), b.length()));
        words.sort(Comparator.comparingInt(String::length));
        words.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println(words);
    }

    private int n = 3;
    class Inner { int read() { return n; } }
    static class Box { int read() { return 8; } }
}
```

在当前源码目录运行 `java Nested.java`，Java 21 实测结果如下。

```text
3
8
5
[pear, kiwi, apple, banana]
[apple, banana, kiwi, pear]
```

## 常见误区与纠正

原练习第 11 项用的 String.CASE_INSENSITIVE_ORDER 是比较器常量，按忽略大小写的字典顺序排列。第 10 项预测的 this$0 在本机 javap 检查中未出现，不能依赖编译器字段名。

## 我的理解与未解决问题

原稿见 [P1764 起](../../1、自己笔记/09-nested-classes/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

长度相同的 pear 和 kiwi 为什么没交换？

参考答案　List.sort 是稳定排序。用长度比较相等时保留先后。换成字典顺序会把 kiwi 放在 pear 前面。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html) · [JLS 第 15 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html)
