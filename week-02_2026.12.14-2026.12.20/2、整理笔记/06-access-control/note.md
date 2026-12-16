---
id: W02-C11
title: "哪些成员能继承，哪些能访问"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/06-access-control/raw.md
---

# 哪些成员能继承，哪些能访问

[本周目录](../README.md) · [原稿 P0870～P1130](../../1、自己笔记/06-access-control/raw.md) · [课程第 112–113 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112)

## 本章要解决的问题

为什么同一个 Dog 对象，换个变量就不能读取 c？

## 核心概念

先问父类成员能否成为子类成员，再问这行代码能否访问它，最后问子类能否改变实现。private 成员不被子类继承，但子类实例中仍有父类声明的实例字段，父类方法可以读写它们。构造器也不被继承。

普通顶层类之间，private 限于本类，省略修饰符限于同包，protected 还允许跨包子类按规则访问，public 在声明类型可访问时对外开放。同一顶层类内的嵌套类型可访问彼此的私有成员。

跨包子类 Dog 访问父类受保护的实例字段时，限定表达式的编译期类型要是 Dog 或其子类。看 com.b.Dog.compareReferences，dog 和 animal 指向同一对象，编译器仍分别检查它们。

## 示例与实践

[原始练习](../../3、练习代码/packages/src/com/b/Dog.java) · [AI 补充完整源码](../../4、完整代码/examples/43-Access/Access.java) · [全部例程](../../4、完整代码/README.md)

```java
public class Access {
    public static void main(String[] args) {
        Child x = new Child();
        System.out.println(x.value());
        System.out.println(Child.shared());
        System.out.println(x.read());
    }

    static class Parent {
        private int value = 7;
        protected int count = 3;
        public final int value() { return value; }
        public static int shared() { return 9; }
    }
    static class Child extends Parent {
        int read() { return count; }
    }
}
```

在当前源码目录运行 `java Access.java`，Java 21 实测结果如下。

```text
7
9
3
```

## 常见误区与纠正

P898～901 把继承和重写混在了一起。满足继承条件的 final 实例方法能继承、不能重写。父类可访问的静态方法可继承，同签名静态方法发生隐藏。接口静态方法另有规则。虚方法表是说明动态分派的一种实现模型。 本节单文件演示可继承的方法。跨包访问见独立的 AccessDemo 工程。

## 我的理解与未解决问题

原稿见 [P0870 起](../../1、自己笔记/06-access-control/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

P1116 说跨包只能用 this 或 super，反例在哪里？

参考答案　dog.c 合法，dog 甚至可以是另一只 Dog。去掉访问限制会掩盖练习真正要观察的声明类型差别。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 6 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)
